package com.example.projeto_filmes.data.repository

import com.example.projeto_filmes.data.api.MovieApiService

class MovieRepository(private val api: MovieApiService) {
    suspend fun getMovies() = api.getMovies()
}
