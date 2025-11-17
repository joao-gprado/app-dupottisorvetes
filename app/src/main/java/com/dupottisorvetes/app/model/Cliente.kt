package com.dupottisorvetes.app.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nome: String,
    val email: String,
    val senha: String,
    val telefone: String? = null,
    val dataCadastro: Long = System.currentTimeMillis()
)
