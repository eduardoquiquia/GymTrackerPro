package com.tecsup.laboratorio7.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tecsup.laboratorio7.config.AppDatabase
import com.tecsup.laboratorio7.screens.perfil.PerfilUsuarioScreen
import com.tecsup.laboratorio7.screens.home.MenuPrincipalScreen
import com.tecsup.laboratorio7.screens.login.LoginScreen
import com.tecsup.laboratorio7.screens.register.RegistroScreen
import com.tecsup.laboratorio7.screens.rutina.AgregarRutinaScreen
import com.tecsup.laboratorio7.screens.rutina.DetalleRutinaScreen
import com.tecsup.laboratorio7.screens.rutina.ListaRutinasScreen

@Composable
fun AppNavHost(navController: NavHostController, db: AppDatabase) {

    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(navController, db)
        }

        composable("registro") {
            RegistroScreen(navController, db)
        }

        composable("menu/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!.toInt()
            MenuPrincipalScreen(navController, userId)
        }

        composable("rutinas/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!.toInt()
            ListaRutinasScreen(navController, db, userId)
        }

        composable("agregar/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!.toInt()
            AgregarRutinaScreen(navController, db, userId)
        }

        composable("detalle/{rutinaId}") { backStack ->
            val id = backStack.arguments?.getString("rutinaId")!!.toInt()
            DetalleRutinaScreen(navController, db, id)
        }

        composable("perfil/{userId}") { backStack ->
            val userId = backStack.arguments?.getString("userId")!!.toInt()
            PerfilUsuarioScreen(navController, db, userId)
        }
    }
}