package com.example.citasmedicasapp.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.citasmedicasapp.data.Cita
import com.example.citasmedicasapp.data.CitasDbHelper
import java.util.Calendar

@Composable
fun EditarCitaScreen(
    navController: NavController,
    id: Int
) {
    val context = LocalContext.current
    val dbHelper = remember { CitasDbHelper(context) }

    val citaOriginal = remember { dbHelper.obtenerCitaPorId(id) }

    if (citaOriginal == null) {
        Text("Cita no encontrada")
        return
    }

    var nombre by remember { mutableStateOf(citaOriginal.nombre) }
    var telefono by remember { mutableStateOf(citaOriginal.telefono) }
    var fecha by remember { mutableStateOf(citaOriginal.fecha) }
    var hora by remember { mutableStateOf(citaOriginal.hora) }
    var error by remember { mutableStateOf("") }

    val calendar = Calendar.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Editar Cita",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                DatePickerDialog(
                    context,
                    { _, year, month, dayOfMonth ->
                        fecha = "$dayOfMonth/${month + 1}/$year"
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Fecha: $fecha")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                TimePickerDialog(
                    context,
                    { _, hourOfDay, minute ->
                        hora = String.format("%02d:%02d", hourOfDay, minute)
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Hora: $hora")
        }

        if (error.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                when {
                    nombre.isBlank() -> {
                        error = "El nombre no puede estar vacío"
                    }

                    telefono.length != 10 || !telefono.all { it.isDigit() } -> {
                        error = "El teléfono debe tener exactamente 10 dígitos"
                    }

                    fecha.isBlank() || hora.isBlank() -> {
                        error = "Debe seleccionar fecha y hora"
                    }

                    else -> {
                        dbHelper.actualizarCita(
                            Cita(
                                id = id,
                                nombre = nombre,
                                telefono = telefono,
                                fecha = fecha,
                                hora = hora
                            )
                        )

                        navController.navigate("lista")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar cambios")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("lista")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}