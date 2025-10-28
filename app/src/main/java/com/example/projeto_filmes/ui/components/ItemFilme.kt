package com.example.projeto_filmes.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projeto_filmes.data.local.Filme

@Composable
fun ItemFilme(
    filme: Filme,
    aoEditar: (Filme) -> Unit,
    aoExcluir: (Filme) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { aoEditar(filme) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text("Título: ${filme.titulo}")
            Text("Diretor: ${filme.diretor}")
            Text("Ano: ${filme.ano}")
        }
    }
}
