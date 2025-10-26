package com.example.projeto_filmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.projeto_filmes.data.api.ApiClient
import com.example.projeto_filmes.data.api.MovieApiService
import com.example.projeto_filmes.data.repository.MovieRepository
import com.example.projeto_filmes.ui.list.MovieListScreen
import com.example.projeto_filmes.ui.list.MovieListViewModel
import com.example.projeto_filmes.data.viewmodel.MovieListViewModelFactory
import com.example.projeto_filmes.ui.detail.MovieDetailScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            // cria instâncias necessárias
            val api = ApiClient.retrofit.create(MovieApiService::class.java)
            val repository = MovieRepository(api)
            val factory = MovieListViewModelFactory(repository)
            val movieListViewModel: MovieListViewModel = viewModel(factory = factory)

            NavHost(navController, startDestination = "list") {
                composable("list") {
                    MovieListScreen(navController, movieListViewModel)
                }
                composable("detail/{movieId}") { backStackEntry ->
                    val movieId = backStackEntry.arguments?.getString("movieId")
                    val movies by movieListViewModel.movies.collectAsState()
                    val movie = movies.find { it.id == movieId }

                    if (movie != null) MovieDetailScreen(movie)
                }
            }
        }
    }
}
