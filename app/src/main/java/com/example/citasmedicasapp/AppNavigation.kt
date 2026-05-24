package com.example.citasmedicasapp

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.citasmedicasapp.screens.DatosPersonalesScreen
import com.example.citasmedicasapp.screens.EditarCitaScreen
import com.example.citasmedicasapp.screens.FechaHoraScreen
import com.example.citasmedicasapp.screens.ListaCitasScreen
import com.example.citasmedicasapp.screens.ResumenCitaScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "datos"
    ) {
        composable("datos") {
            DatosPersonalesScreen(navController)
        }

        composable(
            route = "fechaHora/{nombre}/{telefono}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("telefono") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val telefono = backStackEntry.arguments?.getString("telefono") ?: ""

            FechaHoraScreen(navController, nombre, telefono)
        }

        composable("lista") {
            ListaCitasScreen(navController)
        }

        composable(
            route = "editar/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            EditarCitaScreen(navController, id)
        }

        composable(
            route = "resumen/{nombre}/{telefono}/{fecha}/{hora}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("telefono") { type = NavType.StringType },
                navArgument("fecha") { type = NavType.StringType },
                navArgument("hora") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val telefono = backStackEntry.arguments?.getString("telefono") ?: ""
            val fecha = backStackEntry.arguments?.getString("fecha") ?: ""
            val hora = backStackEntry.arguments?.getString("hora") ?: ""

            ResumenCitaScreen(navController, nombre, telefono, fecha, hora)
        }
    }
}