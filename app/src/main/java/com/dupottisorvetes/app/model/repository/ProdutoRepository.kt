package com.dupottisorvetes.app.model.repository

import androidx.lifecycle.LiveData
import com.dupottisorvetes.app.model.dao.ProdutoDao
import com.dupottisorvetes.app.model.Produto

class ProdutoRepository(private val produtoDao: ProdutoDao) {
    
    val todosProdutos: LiveData<List<Produto>> = produtoDao.buscarTodos()
    val produtosDisponiveis: LiveData<List<Produto>> = produtoDao.buscarDisponiveis()
    
    suspend fun inserir(produto: Produto): Long {
        return produtoDao.inserir(produto)
    }
    
    suspend fun atualizar(produto: Produto) {
        produtoDao.atualizar(produto)
    }
    
    suspend fun deletar(produto: Produto) {
        produtoDao.deletar(produto)
    }
    
    suspend fun buscarPorId(produtoId: Long): Produto? {
        return produtoDao.buscarPorId(produtoId)
    }
    
    fun buscarPorSabor(sabor: String): LiveData<List<Produto>> {
        return produtoDao.buscarPorSabor(sabor)
    }
}
