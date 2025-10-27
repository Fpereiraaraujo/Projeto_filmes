package com.example.projeto_filmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projeto_filmes.data.viewmodel.MovieFormScreen
import com.example.projeto_filmes.ui.detail.MovieDetailScreenWrapper
import com.example.projeto_filmes.ui.list.MovieListScreen
import com.example.projeto_filmes.ui.list.MovieListViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa ViewModel offline
        val viewModel = MovieListViewModel()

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
