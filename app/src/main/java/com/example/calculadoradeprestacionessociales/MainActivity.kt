package com.example.calculadoradeprestacionessociales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.calculadoradeprestacionessociales.ui.PrestacionesScreen
import com.example.calculadoradeprestacionessociales.ui.theme.CalculadoraDePrestacionesSocialesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraDePrestacionesSocialesTheme {
                PrestacionesScreen() // Llamamos a la pantalla principal
            }
        }
    }
}

