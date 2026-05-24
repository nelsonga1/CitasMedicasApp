package com.example.citasmedicasapp.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.net.Uri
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
fun FechaHoraScreen(
    navController: NavController,
    nombre: String,
    telefono: String
) {
    val context = LocalContext.current
    val dbHelper = remember { CitasDbHelper(context) }

    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    val calendar = Calendar.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Seleccionar Fecha y Hora",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text("Paciente: $nombre")
        Text("Teléfono: $telefono")

        Spacer(modifier = Modifier.height(20.dp))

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
            Text(if (fecha.isEmpty()) "Seleccionar fecha" else "Fecha: $fecha")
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
            Text(if (hora.isEmpty()) "Seleccionar hora" else "Hora: $hora")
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
                if (fecha.isEmpty() || hora.isEmpty()) {
                    error = "Debe seleccionar fecha y hora"
                } else {
                    dbHelper.insertarCita(
                        Cita(
                            nombre = nombre,
                            telefono = telefono,
                            fecha = fecha,
                            hora = hora
                        )
                    )

                    val nombreEncoded = Uri.encode(nombre)
                    val telefonoEncoded = Uri.encode(telefono)
                    val fechaEncoded = Uri.encode(fecha)
                    val horaEncoded = Uri.encode(hora)

                    navController.navigate(
                        "resumen/$nombreEncoded/$telefonoEncoded/$fechaEncoded/$horaEncoded"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Cita")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("datos")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }
}