package com.example.projetopdmhalloween

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.FirebaseApp
import ui.Login
import ui.MovieScreen
import ui.MovieViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)

        setContent {//chama a parte visual, nesse caso, composable
            val navController = rememberNavController()// responsavel pela navegacao entre telas, guardando a tela atual

            NavHost(navController = navController, startDestination = "login") {// ele controla a passagem de uma tela para outra, o início é dado pelo login
                composable("login") {
                    Login(navController = navController)
                }
                composable("movie") {// quando o login é feito, passa para o app
                    val movieViewModel: MovieViewModel = viewModel()
                    MovieScreen(viewModel = movieViewModel, navController = navController)
                }
            }
        }
    }
}

