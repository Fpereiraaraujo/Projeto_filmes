package com.example.projeto_filmes.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto_filmes.data.local.Filme
import com.example.projeto_filmes.data.local.FilmeDao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

data class FilmesState(
    val lista: List<Filme> = emptyList(),
    val dialogoAberto: Boolean = false,
    val titulo: String = "",
    val diretor: String = "",
    val ano: Int = 2024,
    val editando: Filme? = null
)

class FilmesViewModel(private val dao: FilmeDao) : ViewModel() {

    private val _estado = MutableStateFlow(FilmesState())
    val estado: StateFlow<FilmesState> = _estado

    init {
        viewModelScope.launch {
            dao.getAll().collect { lista ->
                _estado.value = _estado.value.copy(lista = lista)
            }
        }
    }

    fun abrirCriar() {
        _estado.value = FilmesState(dialogoAberto = true)
    }

    fun abrirEditar(filme: Filme) {
        _estado.value = FilmesState(
            dialogoAberto = true,
            titulo = filme.titulo,
            diretor = filme.diretor,
            ano = filme.ano,
            editando = filme
        )
    }

    fun fecharDialogo() {
        _estado.value = _estado.value.copy(dialogoAberto = false)
    }

    fun onTitulo(valor: String) {
        _estado.value = _estado.value.copy(titulo = valor)
    }

    fun onDiretor(valor: String) {
        _estado.value = _estado.value.copy(diretor = valor)
    }

    fun onAno(valor: Int) {
        _estado.value = _estado.value.copy(ano = valor)
    }

    fun salvar() {
        val est = _estado.value
        viewModelScope.launch {
            val filme = est.editando?.copy(
                titulo = est.titulo,
                diretor = est.diretor,
                ano = est.ano
            ) ?: Filme(titulo = est.titulo, diretor = est.diretor, ano = est.ano)
            dao.insert(filme)
            fecharDialogo()
        }
    }

    fun excluir(filme: Filme) {
        viewModelScope.launch {
            dao.delete(filme)
        }
    }
}
