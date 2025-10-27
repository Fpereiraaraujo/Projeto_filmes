package com.example.projeto_filmes.ui.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.projeto_filmes.data.model.Movie

@Composable
fun MovieListScreen(
    viewModel: MovieListViewModel,
    navController: NavController
) {
    // Observa os filmes do ViewModel
    val movies by viewModel.movies.observeAsState(emptyList())

    if (movies.isEmpty()) {
        // Fallback enquanto não há filmes
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Carregando filmes...")
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        ) {
            items(movies) { movie ->
                MovieCard(movie = movie, viewModel = viewModel, navController = navController)
            }
        }
    }
}
