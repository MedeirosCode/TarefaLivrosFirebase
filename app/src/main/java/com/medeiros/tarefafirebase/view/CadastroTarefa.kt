package com.medeiros.tarefafirebase.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.List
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
fun CadastroTarefa(navController: NavController) {
    var titulo by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    val Auth = Authentication()

    val scope = rememberCoroutineScope()
    val dataSource = DataSource()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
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
    ){
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Cadastrar Livros") },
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
                    onClick = { navController.navigate("ListaTarefa") },
                    containerColor = Purple400
                ) {
                    Icon(Icons.Default.List, contentDescription = "Ir para lista", tint = WHITE)
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título do livro") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição do livro") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = genero,
                    onValueChange = { genero = it },
                    label = { Text("Gênero do livro") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = autor,
                    onValueChange = { autor = it },
                    label = { Text("Autor do livro") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (titulo.isNotEmpty() && descricao.isNotEmpty() && genero.isNotEmpty() && autor.isNotEmpty()) {
                            dataSource.salvarTarefa(
                                titulo, descricao, genero, autor,
                                onSuccess = { mensagem = "✅ Livro salvo com sucesso!" },
                                onFailure = { mensagem = "❌ Erro ao salvar o Livro!" }
                            )
                            titulo = ""; descricao = ""; genero = ""; autor = ""
                        } else {
                            mensagem = "⚠️ Preencha todos os campos!"
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Purple400, contentColor = WHITE)
                ) {
                    Text("Cadastrar Livro")
                }

                AnimatedVisibility(mensagem.isNotEmpty()) {
                    Text(
                        text = mensagem,
                        color = if (mensagem.contains("sucesso")) Color(0xFF2E7D32) else Color.Red,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}
