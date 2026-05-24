package com.example.citasmedicasapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ResumenCitaScreen(
    navController: NavController,
    nombre: String,
    telefono: String,
    fecha: String,
    hora: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cita Confirmada",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text("Paciente: $nombre")
                Text("Teléfono: $telefono")
                Text("Fecha: $fecha")
                Text("Hora: $hora")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("lista")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver todas las citas")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("datos")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agendar otra cita")
        }
    }
}