package com.dupottisorvetes.app.model.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.dupottisorvetes.app.model.Produto

@Dao
interface ProdutoDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(produto: Produto): Long
    
    @Update
    suspend fun atualizar(produto: Produto)
    
    @Delete
    suspend fun deletar(produto: Produto)
    
    @Query("SELECT * FROM produtos WHERE id = :produtoId")
    suspend fun buscarPorId(produtoId: Long): Produto?
    
    @Query("SELECT * FROM produtos WHERE disponivel = 1 ORDER BY nome ASC")
    fun buscarDisponiveis(): LiveData<List<Produto>>
    
    @Query("SELECT * FROM produtos ORDER BY nome ASC")
    fun buscarTodos(): LiveData<List<Produto>>
    
    @Query("SELECT * FROM produtos WHERE sabor LIKE '%' || :sabor || '%'")
    fun buscarPorSabor(sabor: String): LiveData<List<Produto>>
}
