package com.example.calculadoradeprestacionessociales.model
// Esta clase me va a guardar los resultados de todos los cálculos que se hacen en la app tranquilito
data class PrestacionesResultado(
    val prima: Double = 0.0,
    val cesantias: Double = 0.0,
    val interesesCesantias: Double = 0.0,
    val vacaciones: Double = 0.0,
    val total: Double = 0.0
)