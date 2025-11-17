package com.dupottisorvetes.app.view

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dupottisorvetes.app.model.Produto
import com.dupottisorvetes.app.viewmodel.AuthViewModel
import com.dupottisorvetes.app.viewmodel.ProdutoViewModel
import kotlinx.coroutines.launch

object Destinations {
    const val LOGIN_ROUTE = "login"
    const val REGISTER_ROUTE = "register"
    const val CATALOG_ROUTE = "catalog"
    const val ADD_PRODUCT_ROUTE = "add_product"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val produtoViewModel: ProdutoViewModel = viewModel()
    
    val produtos by produtoViewModel.allProdutos.observeAsState(emptyList())
    val loginResult by authViewModel.loginResult.observeAsState()
    val registerResult by authViewModel.registerResult.observeAsState()
    
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    var loginError by remember { mutableStateOf<String?>(null) }
    var loginLoading by remember { mutableStateOf(false) }
    var registerError by remember { mutableStateOf<String?>(null) }
    var registerSuccess by remember { mutableStateOf<String?>(null) }
    var registerLoading by remember { mutableStateOf(false) }

    LaunchedEffect(loginResult) {
        loginResult?.let { result ->
            loginLoading = false
            result.onSuccess {
                loginError = null
                navController.navigate(Destinations.CATALOG_ROUTE) {
                    popUpTo(Destinations.LOGIN_ROUTE) { inclusive = true }
                }
            }.onFailure { exception ->
                loginError = exception.message ?: "Erro ao fazer login"
            }
        }
    }

    LaunchedEffect(registerResult) {
        registerResult?.let { result ->
            registerLoading = false
            result.onSuccess {
                registerError = null
                registerSuccess = "Cadastro realizado com sucesso! Faça login para continuar."
                kotlinx.coroutines.delay(2000)
                navController.navigate(Destinations.LOGIN_ROUTE) {
                    popUpTo(Destinations.REGISTER_ROUTE) { inclusive = true }
                }
            }.onFailure { exception ->
                registerSuccess = null
                registerError = exception.message ?: "Erro ao cadastrar"
            }
        }
    }

    NavHost(navController = navController, startDestination = Destinations.LOGIN_ROUTE) {
        composable(Destinations.LOGIN_ROUTE) {
            LoginScreen(
                onLoginClicked = { email, password ->
                    if (email.isBlank() || password.isBlank()) {
                        loginError = "Preencha todos os campos"
                    } else {
                        loginError = null
                        loginLoading = true
                        authViewModel.login(email, password)
                    }
                },
                onRegisterClicked = {
                    loginError = null
                    registerError = null
                    registerSuccess = null
                    navController.navigate(Destinations.REGISTER_ROUTE)
                },
                errorMessage = loginError,
                isLoading = loginLoading
            )
        }

        composable(Destinations.REGISTER_ROUTE) {
            RegisterScreen(
                onRegisterClicked = { name, email, password, cpf ->
                    when {
                        name.isBlank() || email.isBlank() || password.isBlank() || cpf.isBlank() -> {
                            registerError = "Preencha todos os campos"
                        }
                        !email.contains("@") -> {
                            registerError = "Email inválido"
                        }
                        password.length < 6 -> {
                            registerError = "A senha deve ter no mínimo 6 caracteres"
                        }
                        else -> {
                            registerError = null
                            registerSuccess = null
                            registerLoading = true
                            authViewModel.registrar(name, email, password, cpf)
                        }
                    }
                },
                onBackToLoginClicked = {
                    registerError = null
                    registerSuccess = null
                    navController.popBackStack()
                },
                errorMessage = registerError,
                successMessage = registerSuccess,
                isLoading = registerLoading
            )
        }

        composable(Destinations.CATALOG_ROUTE) {
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    DrawerContent(
                        onLogoutClicked = {
                            loginError = null
                            navController.navigate(Destinations.LOGIN_ROUTE) {
                                popUpTo(0) { inclusive = true }
                            }
                        },
                        onAddProductClicked = {
                            navController.navigate(Destinations.ADD_PRODUCT_ROUTE)
                        },
                        onCloseDrawer = {
                            scope.launch {
                                drawerState.close()
                            }
                        }
                    )
                }
            ) {
                CatalogScreen(
                    produtos = produtos,
                    onMenuClicked = {
                        scope.launch {
                            drawerState.open()
                        }
                    }
                )
            }
        }

        composable(Destinations.ADD_PRODUCT_ROUTE) {
            AddProductScreen(
                onSaveProduct = { nome, sabor, preco, descricao, tamanho, disponivel ->
                    val precoDouble = preco.replace(",", ".").toDoubleOrNull() ?: 0.0
                    val produto = Produto(
                        nome = nome,
                        sabor = sabor,
                        preco = precoDouble,
                        descricao = descricao.ifBlank { null },
                        tamanho = tamanho,
                        disponivel = disponivel
                    )
                    produtoViewModel.insert(produto)
                    navController.popBackStack()
                },
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}
