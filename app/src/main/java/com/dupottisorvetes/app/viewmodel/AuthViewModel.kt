package com.dupottisorvetes.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.dupottisorvetes.app.model.database.AppDatabase
import com.dupottisorvetes.app.model.Cliente
import com.dupottisorvetes.app.model.repository.ClienteRepository
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: ClienteRepository
    private val _loginResult = MutableLiveData<Result<Cliente>>()
    val loginResult: LiveData<Result<Cliente>> = _loginResult
    
    private val _registerResult = MutableLiveData<Result<Long>>()
    val registerResult: LiveData<Result<Long>> = _registerResult
    
    init {
        val clienteDao = AppDatabase.getDatabase(application).clienteDao()
        repository = ClienteRepository(clienteDao)
    }
    
    fun login(email: String, senha: String) {
        viewModelScope.launch {
            try {
                val cliente = repository.autenticar(email, senha)
                if (cliente != null) {
                    _loginResult.value = Result.success(cliente)
                } else {
                    _loginResult.value = Result.failure(Exception("Email ou senha incorretos"))
                }
            } catch (e: Exception) {
                _loginResult.value = Result.failure(e)
            }
        }
    }
    
    fun registrar(nome: String, email: String, senha: String, telefone: String?) {
        viewModelScope.launch {
            try {
                val clienteExistente = repository.buscarPorEmail(email)
                if (clienteExistente != null) {
                    _registerResult.value = Result.failure(Exception("Email já cadastrado"))
                    return@launch
                }
                
                val novoCliente = Cliente(
                    nome = nome,
                    email = email,
                    senha = senha,
                    telefone = telefone
                )
                val id = repository.inserir(novoCliente)
                _registerResult.value = Result.success(id)
            } catch (e: Exception) {
                _registerResult.value = Result.failure(e)
            }
        }
    }
}
