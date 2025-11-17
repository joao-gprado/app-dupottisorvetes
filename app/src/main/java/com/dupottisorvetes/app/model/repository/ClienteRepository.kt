package com.dupottisorvetes.app.model.repository

import androidx.lifecycle.LiveData
import com.dupottisorvetes.app.model.dao.ClienteDao
import com.dupottisorvetes.app.model.Cliente

class ClienteRepository(private val clienteDao: ClienteDao) {
    
    val todosClientes: LiveData<List<Cliente>> = clienteDao.buscarTodos()
    
    suspend fun inserir(cliente: Cliente): Long {
        return clienteDao.inserir(cliente)
    }
    
    suspend fun atualizar(cliente: Cliente) {
        clienteDao.atualizar(cliente)
    }
    
    suspend fun deletar(cliente: Cliente) {
        clienteDao.deletar(cliente)
    }
    
    suspend fun buscarPorId(clienteId: Long): Cliente? {
        return clienteDao.buscarPorId(clienteId)
    }
    
    suspend fun autenticar(email: String, senha: String): Cliente? {
        return clienteDao.autenticar(email, senha)
    }
    
    suspend fun buscarPorEmail(email: String): Cliente? {
        return clienteDao.buscarPorEmail(email)
    }
}
