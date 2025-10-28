package com.example.projeto_filmes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = filme.titulo, style = MaterialTheme.typography.titleMedium)
                Text(text = "Diretor: ${filme.diretor}", style = MaterialTheme.typography.bodyMedium)
                Text(text = "Ano: ${filme.ano}", style = MaterialTheme.typography.bodyMedium)
            }

            Row {
                IconButton(onClick = { aoEditar(filme) }) {
                    Icon(Icons.Filled.Edit, contentDescription = "Editar")
                }
                IconButton(onClick = { aoExcluir(filme) }) {
                    Icon(Icons.Filled.Delete, contentDescription = "Excluir")
                }
            }
        }
    }
}
