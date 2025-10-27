package com.example.projeto_filmes.data.repository

import com.example.projeto_filmes.data.api.MovieApiService
import com.example.projeto_filmes.data.model.Movie

class MovieRepository(private val api: MovieApiService) {

    private val localMovies = mutableListOf<Movie>() // armazenamento local temporário

    // Busca filmes da API + local
    suspend fun getMovies(): List<Movie> {
        val apiMovies = try {
            api.getMovies()
        } catch (e: Exception) {
            emptyList()
        }
        return apiMovies + localMovies
    }

    // Inserir filme localmente
    fun insertMovie(movie: Movie) {
        localMovies.add(movie)
    }

    // Atualizar filme localmente
    fun updateMovie(movie: Movie) {
        val index = localMovies.indexOfFirst { it.id == movie.id }
        if (index != -1) {
            localMovies[index] = movie
        }
    }

    // Deletar filme localmente
    fun deleteMovie(movie: Movie) {
        localMovies.removeAll { it.id == movie.id }
    }
}
