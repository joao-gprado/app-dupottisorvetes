package com.dupottisorvetes.app.model.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.dupottisorvetes.app.model.Cliente

@Dao
interface ClienteDao {
    
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun inserir(cliente: Cliente): Long
    
    @Update
    suspend fun atualizar(cliente: Cliente)
    
    @Delete
    suspend fun deletar(cliente: Cliente)
    
    @Query("SELECT * FROM clientes WHERE id = :clienteId")
    suspend fun buscarPorId(clienteId: Long): Cliente?
    
    @Query("SELECT * FROM clientes WHERE email = :email AND senha = :senha LIMIT 1")
    suspend fun autenticar(email: String, senha: String): Cliente?
    
    @Query("SELECT * FROM clientes WHERE email = :email LIMIT 1")
    suspend fun buscarPorEmail(email: String): Cliente?
    
    @Query("SELECT * FROM clientes ORDER BY nome ASC")
    fun buscarTodos(): LiveData<List<Cliente>>
}
