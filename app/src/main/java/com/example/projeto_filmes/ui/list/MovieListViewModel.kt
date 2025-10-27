package com.example.projeto_filmes.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto_filmes.data.model.Movie
import com.example.projeto_filmes.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieListViewModel(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = MutableLiveData<List<Movie>>(emptyList())
    val movies: LiveData<List<Movie>> = _movies

    // Busca filmes do repository e atualiza LiveData
    fun fetchMovies() {
        viewModelScope.launch {
            try {
                val response = repository.getMovies()
                _movies.value = response
            } catch (e: Exception) {
                _movies.value = emptyList()
            }
        }
    }

    // Retorna um LiveData<Movie?> para Compose observar
    fun getMovieByIdLiveData(id: String): LiveData<Movie?> {
        val result = MutableLiveData<Movie?>()
        result.value = _movies.value?.find { it.id == id }
        return result
    }

    fun insertMovie(movie: Movie) {
        val currentList = _movies.value?.toMutableList() ?: mutableListOf()
        currentList.add(movie)
        _movies.value = currentList
        repository.insertMovie(movie) // salva no repository
    }

    fun updateMovie(movie: Movie) {
        val currentList = _movies.value?.toMutableList() ?: mutableListOf()
        val index = currentList.indexOfFirst { it.id == movie.id }
        if (index != -1) {
            currentList[index] = movie
            _movies.value = currentList
            repository.updateMovie(movie) // atualiza no repository
        }
    }

    fun deleteMovie(movie: Movie) {
        val currentList = _movies.value?.toMutableList() ?: mutableListOf()
        currentList.removeAll { it.id == movie.id }
        _movies.value = currentList
        repository.deleteMovie(movie) // remove do repository
    }
}
