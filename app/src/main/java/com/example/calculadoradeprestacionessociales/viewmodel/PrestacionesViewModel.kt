package com.example.calculadoradeprestacionessociales.viewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculadoradeprestacionessociales.model.PrestacionesResultado
import java.text.NumberFormat
import java.util.Locale
    // puse mas atencion en comentar esta parte porque es como la mas importante por la implementacion de la logica
        // a presentacionesScreen no le hice mayor cosa no me parecio tan relevante.
class PrestacionesViewModel : ViewModel() {

    // Aca vamos hacer los campos principales
    var salario = mutableStateOf("")
    var diasTrabajados = mutableStateOf("")
    var tieneAuxilio = mutableStateOf(false)

    // Vamos a tener el resultado general por esta parte
    var resultado = mutableStateOf(PrestacionesResultado())

    // Este apartado es para los errores😊
    var mostrarError = mutableStateOf(false)
    var mensajeError = mutableStateOf("")

    companion object {
        const val SALARIO_MINIMO = 1300000.0
        const val AUXILIO_TRANSPORTE = 162000.0
        const val DIAS_ANIO = 360
    }

    // Con esta funsion hacemos como una especie de formato, osea la ponemos en formato pesos colombianos.💸👌😁
    private fun formatearCOP(valor: Double): String {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        return formato.format(valor)
    }

    // Aca Vamos a calcular las prestaciones como debe de ser.
    fun calcularPrestaciones() {
        val salarioNum = salario.value.toDoubleOrNull()
        val diasNum = diasTrabajados.value.toIntOrNull()

        // Validaciones para que esto funsione bien o si no paila
        if (salarioNum == null || salarioNum <= 0) {
            mostrarError.value = true
            mensajeError.value = "Por favor ingrese un salario válido."
            return
        }

        if (diasNum == null || diasNum <= 0 || diasNum > DIAS_ANIO) {
            mostrarError.value = true
            mensajeError.value = "Los días deben estar entre 1 y 360."
            return
        }

        mostrarError.value = false

        // UY esta parte es para aplicar o bueno ver si la persona aplica el auxilio
        val aplicaAuxilio = salarioNum <= (2 * SALARIO_MINIMO)
        val auxilio = if (aplicaAuxilio) AUXILIO_TRANSPORTE else 0.0

        // Aqui vamos hacer es la de calculos con cuidado, la mas tediosa porque no sabia como se manejaban bien esas cosas de los salarios y asi.
        val prima = (salarioNum * diasNum) / DIAS_ANIO
        val cesantias = ((salarioNum + auxilio) * diasNum) / DIAS_ANIO
        val intereses = (cesantias * diasNum * 0.12) / DIAS_ANIO
        val vacaciones = (salarioNum * diasNum) / 720
        val total = prima + cesantias + intereses + vacaciones

        // Actualizo el resultado
        resultado.value = PrestacionesResultado(prima, cesantias, intereses, vacaciones, total)
    }

    // la mas facil jajajaja la limpia campos
    fun limpiarCampos() {
        salario.value = ""
        diasTrabajados.value = ""
        tieneAuxilio.value = false
        resultado.value = PrestacionesResultado()
        mostrarError.value = false
        mensajeError.value = ""
    }
}