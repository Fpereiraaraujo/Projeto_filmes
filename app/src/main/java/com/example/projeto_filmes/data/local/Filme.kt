package com.example.projeto_filmes.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "filmes")
data class Filme(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    var titulo: String,
    var diretor: String,
    var ano: Int
)
