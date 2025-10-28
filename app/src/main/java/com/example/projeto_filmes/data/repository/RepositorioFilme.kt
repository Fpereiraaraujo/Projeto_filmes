package com.example.projeto_filmes.data.repository

import com.example.projeto_filmes.data.local.Filme
import com.example.projeto_filmes.data.local.FilmeDao
import kotlinx.coroutines.flow.Flow

// Camada de acesso aos dados
class RepositorioFilme(private val dao: FilmeDao) {

    /** Observa todos os filmes */
    fun observarFilmes(): Flow<List<Filme>> = dao.getAll()

    /** Adiciona um novo filme */
    suspend fun adicionar(filme: Filme) = dao.insert(filme)

    /** Atualiza um filme existente */
    suspend fun atualizar(filme: Filme) = dao.atualizar(filme)

    /** Remove um filme */
    suspend fun excluir(filme: Filme) = dao.delete(filme)
}
