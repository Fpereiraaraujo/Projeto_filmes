package com.example.projeto_filmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projeto_filmes.data.api.ApiClient
import com.example.projeto_filmes.data.api.MovieApiService
import com.example.projeto_filmes.data.repository.MovieRepository
import com.example.projeto_filmes.data.viewmodel.MovieFormScreen
import com.example.projeto_filmes.data.viewmodel.MovieListViewModelFactory
import com.example.projeto_filmes.ui.detail.MovieDetailScreen
import com.example.projeto_filmes.ui.list.MovieListScreen
import com.example.projeto_filmes.ui.list.MovieListViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa API, Repository e ViewModel
        val api = com.example.projeto_filmes.data.api.ApiClient.retrofit.create(
            com.example.projeto_filmes.data.api.MovieApiService::class.java
        )
        val repository = com.example.projeto_filmes.data.repository.MovieRepository(api)
        val viewModel = MovieListViewModel(repository)

        setContent {
            val navController = rememberNavController()

            Surface(color = MaterialTheme.colorScheme.background) {
                NavHost(navController = navController, startDestination = "list") {

                    // Lista de filmes
                    composable("list") {
                        MovieListScreen(viewModel = viewModel, navController = navController)
                    }

                    // Detalhe do filme
                    composable("detail/{movieId}") { backStackEntry ->
                        val movieId = backStackEntry.arguments?.getString("movieId")
                        movieId?.let {
                            // Delegamos a observação para dentro de MovieDetailScreen
                            MovieDetailScreenWrapper(movieId = it, viewModel = viewModel)
                        }
                    }

                    // Formulário para novo/editar filme
                    composable("form/{movieId?}") { backStackEntry ->
                        val movieId = backStackEntry.arguments?.getString("movieId")
                        MovieFormScreen(movieId = movieId, viewModel = viewModel, navController = navController)
                    }
                }
            }
        }
    }
}

// Wrapper para observar LiveData dentro de um @Composable
@Composable
fun MovieDetailScreenWrapper(movieId: String, viewModel: MovieListViewModel) {
    val movie by viewModel.getMovieByIdLiveData(movieId).observeAsState()
    movie?.let {
        MovieDetailScreen(movie = it)
    }
}
