package com.example.projeto_filmes.ui.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.projeto_filmes.data.model.Movie
import androidx.navigation.NavController
import androidx.compose.foundation.clickable


@Composable
fun MovieListScreen(
    navController: NavController,
    viewModel: MovieListViewModel,
    modifier: Modifier = Modifier
) {
    val movies by viewModel.movies.collectAsState()

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(8.dp)
    ) {
        items(movies) { movie ->
            MovieCard(movie) {
                navController.navigate("detail/${movie.id}") // navegação para detalhe
            }
        }
    }
}
@Composable
fun MovieCard(movie: Movie, onClick: () -> Unit) { // adiciona callback
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() } // clique
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.poster_path}",
                contentDescription = movie.title,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = movie.title, style = MaterialTheme.typography.titleMedium)
                Text(text = movie.overview, maxLines = 3)
            }
        }
    }
}