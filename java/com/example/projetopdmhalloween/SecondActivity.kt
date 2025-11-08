package com.example.projetopdmhalloween

import ui.Login
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ui.MovieScreen
import ui.MovieViewModel
import com.example.projetopdmhalloween.ui.theme.ProjetoPDMHalloweenTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {//chama a parte visual, nesse caso, composable
            val navController = rememberNavController()// responsavel pela navegacao entre telas, guardando a tela atual
            val movieViewModel: MovieViewModel = viewModel()

            NavHost(navController = navController, startDestination = "movie") {// ele controla a passagem de uma tela para outra, o início é dado pelo app
                composable("movie") {
                    MovieScreen(viewModel = movieViewModel, navController = navController)
                }
                composable("login") {// quando o logout é feito, passa para a tela de login
                    Login(navController = navController)
                }
            }
        }

    }
}
