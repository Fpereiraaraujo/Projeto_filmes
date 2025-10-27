package com.example.projeto_filmes.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.projeto_filmes.data.model.Movie
import androidx.navigation.NavController

@Composable
fun MovieCard(
    movie: Movie,
    viewModel: MovieListViewModel,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        ) {
            // Poster do filme com fallback
            AsyncImage(
                model = movie.posterPath?.let { "https://image.tmdb.org/t/p/w500$it" } ?: "",
                contentDescription = movie.title ?: "Sem título",
                modifier = Modifier
                    .size(100.dp)
                    .padding(4.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Título e descrição
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = movie.title ?: "Sem título",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = movie.overview ?: "Sem descrição",
                    maxLines = 3,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Botões Editar / Excluir
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Editar",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.clickable {
                        navController.navigate("form/${movie.id}")
                    }
                )
                Text(
                    text = "Excluir",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.clickable {
                        viewModel.deleteMovie(movie)
                    }
                )
            }
        }
    }
}
