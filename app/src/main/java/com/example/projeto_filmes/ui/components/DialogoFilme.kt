package com.example.projeto_filmes.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier

@Composable
fun DialogoFilme(
    titulo: String,
    diretor: String,
    ano: Int,
    onTitulo: (String) -> Unit,
    onDiretor: (String) -> Unit,
    onAno: (Int) -> Unit,
    onFechar: () -> Unit,
    onConfirmar: () -> Unit,
    editando: Boolean
) {
    AlertDialog(
        onDismissRequest = onFechar,
        title = { Text(if (editando) "Editar Filme" else "Novo Filme") },
        text = {
            Column {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = onTitulo,
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = diretor,
                    onValueChange = onDiretor,
                    label = { Text("Diretor") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = ano.toString(),
                    onValueChange = { v -> v.toIntOrNull()?.let(onAno) },
                    label = { Text("Ano") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = { TextButton(onClick = onConfirmar) { Text("Salvar") } },
        dismissButton = { TextButton(onClick = onFechar) { Text("Cancelar") } }
    )
}
