package com.example.faltauno
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

// viewmodel central para administrar el estado y la logica de negocio
class FaltaUnoViewModel : ViewModel() {

    // control de ventanas emergentes
    var mostrarPopupSesion by mutableStateOf(false)
    var mostrarPopupCancelar by mutableStateOf(false)

    // datos del usuario activo
    var usuarioActual by mutableStateOf(DatosPrueba.usuarioActual)

    // listas reactivas que actualizan la interfaz automaticamente al modificarse
    val listaRetas = mutableStateListOf<Reta>().apply {
        addAll(DatosPrueba.listaRetas)
    }
    val listaHistorial = mutableStateListOf<HistorialPartido>().apply {
        addAll(DatosPrueba.listaHistorial)
    }
    val jugadoresDetalle = mutableStateListOf<JugadorInscrito>().apply {
        addAll(DatosPrueba.jugadoresDetalle)
    }

    // partido seleccionado actualmente para mostrar en la vista de detalles
    var retaSeleccionada by mutableStateOf(DatosPrueba.listaRetas[0])

    // selecciona una reta especifica antes de que NavController cambie la pantalla
    fun verDetallesReta(reta: Reta) {
        retaSeleccionada = reta
    }

    // funcion lista para conectar el formulario de creacion de retas
    fun agregarNuevaReta(deporte: String, cancha: String, horario: String, cupo: Int) {
        val icono = if (deporte.contains("Fútbol")) "⚽" else "🏀"
        val formato = if (deporte.contains("Fútbol")) "5vs5" else "3vs3"
        val nuevaReta = Reta(
            id = listaRetas.size + 1,
            deporte = "Reta de ${deporte.lowercase()}",
            icono = icono,
            formato = formato,
            cancha = cancha,
            fecha = "HOY",
            horario = horario,
            inscritos = 1,
            cupoTotal = cupo,
            organizador = usuarioActual.apodo,
            repOrganizador = usuarioActual.reputacion,
            estado = "Confirmado ✔️"
        )
        listaRetas.add(0, nuevaReta)
    }

    // aplica la penalizacion de reputacion al cancelar asistencia
    fun confirmarCancelacionAsistencia() {
        val nuevaRep = (usuarioActual.reputacion - 1).coerceAtLeast(0)
        usuarioActual = usuarioActual.copy(reputacion = nuevaRep)
        mostrarPopupCancelar = false
    }

    // oculta el popup para que NavController ejecute la salida
    fun confirmarCierreSesion() {
        mostrarPopupSesion = false
    }
}