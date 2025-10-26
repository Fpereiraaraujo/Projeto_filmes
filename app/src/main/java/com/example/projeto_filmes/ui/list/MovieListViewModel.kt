package com.example.projeto_filmes.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import com.example.projeto_filmes.data.model.Movie
import com.example.projeto_filmes.data.repository.MovieRepository
import kotlinx.coroutines.launch

class MovieListViewModel(private val repository: MovieRepository) : ViewModel() {

    private val _movies = MutableLiveData<List<Movie>>()
    val movies: LiveData<List<Movie>> = _movies

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchMovies() {
        viewModelScope.launch {
            try {
                _movies.value = repository.getMovies()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}
