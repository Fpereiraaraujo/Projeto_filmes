package com.example.projeto_filmes.data.viewmodel

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.projeto_filmes.data.model.Movie
import com.example.projeto_filmes.ui.list.MovieListViewModel
import java.util.UUID


@Composable
fun MovieFormScreen(
    movieId: String?,
    viewModel: MovieListViewModel,
    navController: NavController
) {
    val movie by movieId?.let { viewModel.getMovieByIdLiveData(it).observeAsState() } ?: remember { mutableStateOf(null) }


    var title by remember { mutableStateOf(movie?.title ?: "") }
    var overview by remember { mutableStateOf(movie?.overview ?: "") }
    var posterPath by remember { mutableStateOf(movie?.posterPath ?: "") }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TextField(value = title, onValueChange = { title = it }, label = { Text("Título") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = overview, onValueChange = { overview = it }, label = { Text("Descrição") })
        Spacer(modifier = Modifier.height(8.dp))
        TextField(value = posterPath, onValueChange = { posterPath = it }, label = { Text("Poster URL") })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val newMovie = Movie(
                id = movie?.id ?: UUID.randomUUID().toString(),
                title = title,
                overview = overview,
                posterPath = posterPath
            )
            if (movie == null) viewModel.insertMovie(newMovie)
            else viewModel.updateMovie(newMovie)
            navController.popBackStack()
        }) {
            Text("Salvar")
        }
    }
}
