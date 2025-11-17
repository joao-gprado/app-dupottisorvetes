package com.dupottisorvetes.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.dupottisorvetes.app.model.database.AppDatabase
import com.dupottisorvetes.app.model.Produto
import com.dupottisorvetes.app.model.repository.ProdutoRepository
import kotlinx.coroutines.launch

class ProdutoViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: ProdutoRepository
    val todosProdutos: LiveData<List<Produto>>
    val produtosDisponiveis: LiveData<List<Produto>>
    
    private val _inserirResult = MutableLiveData<Result<Long>>()
    val inserirResult: LiveData<Result<Long>> = _inserirResult
    
    init {
        val produtoDao = AppDatabase.getDatabase(application).produtoDao()
        repository = ProdutoRepository(produtoDao)
        todosProdutos = repository.todosProdutos
        produtosDisponiveis = repository.produtosDisponiveis
    }
    
    fun inserirProduto(produto: Produto) {
        viewModelScope.launch {
            try {
                val id = repository.inserir(produto)
                _inserirResult.value = Result.success(id)
            } catch (e: Exception) {
                _inserirResult.value = Result.failure(e)
            }
        }
    }
    
    fun atualizarProduto(produto: Produto) {
        viewModelScope.launch {
            try {
                repository.atualizar(produto)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    
    fun deletarProduto(produto: Produto) {
        viewModelScope.launch {
            try {
                repository.deletar(produto)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    
    fun buscarPorSabor(sabor: String): LiveData<List<Produto>> {
        return repository.buscarPorSabor(sabor)
    }

    fun insert(produto: Produto) = inserirProduto(produto)
    val allProdutos: LiveData<List<Produto>> get() = todosProdutos
}
