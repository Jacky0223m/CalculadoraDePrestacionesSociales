package com.example.calculadoradeprestacionessociales.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType // aqui ya no cometi el error de la importacion pero si me
import androidx.compose.ui.unit.dp          // tocor hacer una implementacion en el build.gradle.kts para poder que me aceptara bien
import androidx.lifecycle.viewmodel.compose.viewModel   // el keyboardOptions que fue una masacre 😒
import com.example.calculadoradeprestacionessociales.viewmodel.PrestacionesViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel = viewModel()) {
    val salario by viewModel.salario
    val dias by viewModel.diasTrabajados
    val errorActivo by viewModel.mostrarError
    val mensaje by viewModel.mensajeError
    val resultado by viewModel.resultado
    val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Calculadora de Prestaciones Sociales",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(25.dp))

        OutlinedTextField(
            value = salario,
            onValueChange = { viewModel.salario.value = it },
            label = { Text("Salario Mensual ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(15.dp))

        OutlinedTextField(
            value = dias,
            onValueChange = { viewModel.diasTrabajados.value = it },
            label = { Text("Días trabajados (máx. 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.calcularPrestaciones() }) {
                Text("Calcular")
            }
            Button(onClick = { viewModel.limpiarCampos() }) {
                Text("Limpiar")
            }
        }

        if (errorActivo) {
            Spacer(Modifier.height(10.dp))
            Text(mensaje, color = MaterialTheme.colorScheme.error)
        }

        if (resultado.total > 0) {
            Spacer(Modifier.height(30.dp))
            Text("Resultados", style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(10.dp))
            Text("Prima de servicios: ${formato.format(resultado.prima)}")
            Text("Cesantías: ${formato.format(resultado.cesantias)}")
            Text("Intereses s/Cesantías: ${formato.format(resultado.interesesCesantias)}")
            Text("Vacaciones: ${formato.format(resultado.vacaciones)}")

            Spacer(Modifier.height(15.dp))
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "TOTAL: ${formato.format(resultado.total)}",
                    modifier = Modifier.padding(15.dp)
                )
            }
        }
    }
}
