package com.example.projeto_filmes.data.db

import androidx.room.*
import com.example.filmes.data.model.Movie

@Dao
interface MovieDao {

    @Query("SELECT * FROM movies")
    suspend fun getAllMovies(): List<Movie>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveMovie(movie: Movie)

    @Delete
    suspend fun deleteMovie(movie: Movie)
}