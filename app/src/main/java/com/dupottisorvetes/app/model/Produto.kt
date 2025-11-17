package com.dupottisorvetes.app.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "produtos")
data class Produto(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val sabor: String,
    val preco: Double,
    val descricao: String? = null,
    val tamanho: String,
    val disponivel: Boolean = true,
    val imagemUrl: String? = null
)
