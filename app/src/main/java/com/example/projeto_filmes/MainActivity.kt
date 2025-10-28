package com.example.projeto_filmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projeto_filmes.data.local.FilmeDatabase
import com.example.projeto_filmes.ui.FilmesViewModel
import com.example.projeto_filmes.ui.screen.TelaListaFilmes

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = FilmeDatabase.getDatabase(this).filmeDao()

        // Criando um ViewModelProvider.Factory para passar o DAO
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return FilmesViewModel(dao) as T
            }
        }

        setContent {
            // Agora usamos viewModel() com a factory
            val vm: FilmesViewModel = viewModel(factory = factory)
            TelaListaFilmes(vm)
        }
    }
}
