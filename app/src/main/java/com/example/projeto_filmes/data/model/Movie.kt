package com.example.projeto_filmes.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movies")
data class Movie(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val director: String,
    val release_date: String,
    val image: String?
)
