package com.medeiros.tarefafirebase.view

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.medeiros.tarefafirebase.ui.theme.Purple400
import com.medeiros.tarefafirebase.ui.theme.WHITE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExibirDetalhes(
    navController: NavController,
    titulo: String,
    descricao: String,
    genero: String,
    autor: String
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📖 Detalhes do Livro") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple400,

                    titleContentColor = WHITE
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = WHITE)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("📌 Título: $titulo", style = MaterialTheme.typography.titleMedium)
            Text("📝 Descrição: $descricao", style = MaterialTheme.typography.bodyMedium)
            Text("📂 Gênero: $genero", style = MaterialTheme.typography.bodyMedium)
            Text("👤 Autor: $autor", style = MaterialTheme.typography.bodyMedium)
        }
    }
}
