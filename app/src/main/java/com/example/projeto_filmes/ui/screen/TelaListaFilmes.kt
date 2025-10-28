package com.example.projeto_filmes.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projeto_filmes.data.local.Filme
import com.example.projeto_filmes.ui.FilmesViewModel
import com.example.projeto_filmes.ui.components.DialogoFilme
import com.example.projeto_filmes.ui.components.ItemFilme
import kotlinx.coroutines.launch

// Tela principal
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaListaFilmes(vm: FilmesViewModel) {
    val estado = vm.estado.collectAsState().value

    // busca e ordenação
    var busca by remember { mutableStateOf("") }
    var ordenarPorTitulo by remember { mutableStateOf(true) }

    // confirmação de exclusão
    var confirmarExclusaoDe: Filme? by remember { mutableStateOf(null) }

    // snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // lista filtrada/ordenada
    val listaExibida = remember(estado.lista, busca, ordenarPorTitulo) {
        val base = if (busca.isBlank()) estado.lista
        else estado.lista.filter { it.titulo.contains(busca, ignoreCase = true) }

        if (ordenarPorTitulo) base.sortedBy { it.titulo.lowercase() }
        else base.sortedBy { it.ano }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Meus Filmes") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                ),
                actions = {
                    // alterna ordenação título/ano
                    IconButton(onClick = { ordenarPorTitulo = !ordenarPorTitulo }) {
                        Icon(Icons.Filled.Sort, contentDescription = "Ordenar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { vm.abrirCriar() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Adicionar")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(12.dp)
                .fillMaxSize()
        ) {
            // campo de busca
            OutlinedTextField(
                value = busca,
                onValueChange = { busca = it },
                label = { Text("Buscar por título") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))

            if (listaExibida.isEmpty()) {
                Text("Nenhum filme encontrado.", style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(8.dp))
                Text("Adicione um filme no botão + ou ajuste a busca.",
                    style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listaExibida, key = { it.id }) { filme ->
                        ItemFilme(
                            filme = filme,
                            aoEditar = vm::abrirEditar,
                            aoExcluir = { confirmarExclusaoDe = it }
                        )
                    }
                }
            }
        }

        // diálogo criar/editar
        if (estado.dialogoAberto) {
            DialogoFilme(
                titulo = estado.titulo,
                diretor = estado.diretor,
                ano = estado.ano,
                onTitulo = vm::onTitulo,
                onDiretor = vm::onDiretor,
                onAno = vm::onAno,
                onFechar = vm::fecharDialogo,
                onConfirmar = {
                    vm.salvar()
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = if (estado.editando == null) "Filme adicionado" else "Filme atualizado",
                            withDismissAction = true,
                            duration = SnackbarDuration.Short
                        )
                    }
                },
                editando = estado.editando != null
            )
        }

        // diálogo de confirmação de exclusão
        if (confirmarExclusaoDe != null) {
            val alvo = confirmarExclusaoDe!!
            AlertDialog(
                onDismissRequest = { confirmarExclusaoDe = null },
                title = { Text("Excluir filme") },
                text = { Text("Deseja excluir \"${alvo.titulo}\"?") },
                confirmButton = {
                    TextButton(onClick = {
                        vm.excluir(alvo)
                        confirmarExclusaoDe = null
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Filme excluído",
                                withDismissAction = true,
                                duration = SnackbarDuration.Short
                            )
                        }
                    }) { Text("Excluir") }
                },
                dismissButton = {
                    TextButton(onClick = { confirmarExclusaoDe = null }) { Text("Cancelar") }
                }
            )
        }
    }

    // feedback inicial se a lista estiver vazia pela primeira vez
    LaunchedEffect(estado.lista.isEmpty()) {
        if (estado.lista.isEmpty()) {
            snackbarHostState.showSnackbar(
                message = "Toque no + para adicionar seu primeiro filme",
                withDismissAction = true,
                duration = SnackbarDuration.Short
            )
        }
    }
}