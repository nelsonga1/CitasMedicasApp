package com.example.citasmedicasapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.citasmedicasapp.data.Cita
import com.example.citasmedicasapp.data.CitasDbHelper

@Composable
fun ListaCitasScreen(navController: NavController) {
    val context = LocalContext.current
    val dbHelper = remember { CitasDbHelper(context) }

    var citas by remember { mutableStateOf(dbHelper.obtenerCitas()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Citas Agendadas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                navController.navigate("datos")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear nueva cita")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (citas.isEmpty()) {
            Text("No hay citas registradas.")
        } else {
            LazyColumn {
                items(citas) { cita ->
                    CitaItem(
                        cita = cita,
                        onEditar = {
                            navController.navigate("editar/${cita.id}")
                        },
                        onEliminar = {
                            dbHelper.eliminarCita(cita.id)
                            citas = dbHelper.obtenerCitas()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CitaItem(
    cita: Cita,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Paciente: ${cita.nombre}")
            Text("Teléfono: ${cita.telefono}")
            Text("Fecha: ${cita.fecha}")
            Text("Hora: ${cita.hora}")

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                Button(onClick = onEditar) {
                    Text("Editar")
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedButton(onClick = onEliminar) {
                    Text("Eliminar")
                }
            }
        }
    }
}