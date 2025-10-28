package com.example.projeto_filmes.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FilmeDao {

    @Query("SELECT * FROM filmes")
    fun getAll(): Flow<List<Filme>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(filme: Filme)

    @Update
    suspend fun atualizar(filme: Filme)

    @Delete
    suspend fun delete(filme: Filme)
}
