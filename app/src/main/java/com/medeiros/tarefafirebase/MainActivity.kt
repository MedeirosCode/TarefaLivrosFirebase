package com.medeiros.tarefafirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.medeiros.tarefafirebase.ui.theme.TarefaFirebaseTheme
import com.medeiros.tarefafirebase.view.Cadastro
import com.medeiros.tarefafirebase.view.CadastroTarefa
import com.medeiros.tarefafirebase.view.ExibirDetalhes
import com.medeiros.tarefafirebase.view.ListaTarefa
import com.medeiros.tarefafirebase.view.Login

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarefaFirebaseTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "Login") {
                    composable(route = "Login"){
                        Login(navController)
                    }
                    composable(route = "Cadastro"){
                        Cadastro(navController)
                    }

                    composable("CadastroTarefa") { CadastroTarefa(navController) }
                    composable("ListaTarefa") { ListaTarefa(navController) }
                    composable("ExibirDetalhes/{titulo}/{descricao}/{genero}/{autor}") {
                        ExibirDetalhes(
                            navController = navController,
                            titulo = it.arguments?.getString("titulo") ?: "",
                            descricao = it.arguments?.getString("descricao") ?: "",
                            genero = it.arguments?.getString("genero") ?: "",
                            autor = it.arguments?.getString("autor") ?: ""
                        )
                    }


                    }
                }
            }
        }
    }

