package com.medeiros.tarefafirebase.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.medeiros.tarefafirebase.datasource.Authentication
import com.medeiros.tarefafirebase.datasource.DataSource
import com.medeiros.tarefafirebase.ui.theme.Purple400
import com.medeiros.tarefafirebase.ui.theme.WHITE
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaTarefa(navController: NavController) {
    val dataSource = DataSource()
    var listaTarefas by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    val Auth = Authentication()

    LaunchedEffect(Unit) {
        dataSource.listarTarefas(
            onResult = { tarefas -> listaTarefas = tarefas },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavigationDrawerItem(
                    label = { Text("Usuário", fontWeight = FontWeight.Bold) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text(Auth.user?.email.toString()) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text( "Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "")} ,
                    onClick = {
                        Auth.logout()
                        navController.navigate("Login")
                    }
                )

                HorizontalDivider()
                Text("Menu de Opções", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)

                NavigationDrawerItem(
                    label = { Text(text = "Lista de Tarefas") },
                    selected = false,
                    onClick = { navController.navigate("ListaTarefa") }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastrar Tarefas") },
                    selected = false,
                    onClick = { navController.navigate("CadastroTarefa")}
                )
                // ...other drawer items
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("📖 Livros Cadastrados") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (drawerState.isClosed) drawerState.open() else drawerState.close()
                                }
                            }
                        ) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = WHITE)
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { navController.navigate("CadastroTarefa") },
                    containerColor = Purple400
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar", tint = WHITE)
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(12.dp)
            ) {
                if (listaTarefas.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Nenhum livro cadastrado ainda 📭",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(listaTarefas) { tarefa ->
                            val titulo = tarefa["tarefa"] as? String ?: "Sem título"
                            val descricao = tarefa["descricao"] as? String ?: "Sem descrição"
                            val genero = tarefa["genero"] as? String ?: "Sem gênero"
                            val autor = tarefa["autor"] as? String ?: "Sem autor"

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(titulo,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Row {
                                        IconButton(
                                            onClick = {
                                                dataSource.deletarTarefa(titulo)
                                                navController.navigate("ListaTarefa")
                                            }
                                        ) {
                                            Icon(Icons.Default.Delete, contentDescription = "DeletarTudo", tint = Color.Red)
                                        }
                                        IconButton(
                                            onClick = {
                                                navController.navigate("ExibirDetalhes/$titulo/$descricao/$genero/$autor")
                                            }
                                        ) {
                                            Icon(Icons.Default.Info, contentDescription = "Detalhes")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (mensagem.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text(text = mensagem, color = Color.Red, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
