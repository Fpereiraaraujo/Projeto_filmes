package com.example.projeto_filmes.data.api

import com.example.projeto_filmes.data.model.Movie
import retrofit2.http.GET

interface MovieApiService {
    @GET("films")
    suspend fun getMovies(): List<Movie>
}
