package com.example.faltauno

// modelo para representar a un estudiante o jugador
data class Usuario(
    val matricula: String,
    val apodo: String,
    val correo: String,
    val reputacion: Int,
    val nivel: String,
    val deportePrincipal: String,
    val horariosLibres: List<String>
)

// modelo para representar un partido o reta
data class Reta(
    val id: Int,
    val deporte: String,
    val icono: String,
    val formato: String,
    val cancha: String,
    val fecha: String,
    val horario: String,
    val inscritos: Int,
    val cupoTotal: Int,
    val organizador: String,
    val repOrganizador: Int,
    val estado: String = "Disponible"
)

// modelo para los jugadores dentro del detalle de una reta
data class JugadorInscrito(
    val numero: Int,
    val nombre: String,
    val estrellas: Int,
    val esNuevo: Boolean = false
)

// modelo para el historial de partidos pasados
data class HistorialPartido(
    val id: Int,
    val titulo: String,
    val impactoReputacion: String
)

// objeto temporal con datos de prueba para simular la base de datos
object DatosPrueba {
    val usuarioActual = Usuario(
        matricula = "2530060",
        apodo = "Kevin S.",
        correo = "2530060@upv.edu.mx",
        reputacion = 5,
        nivel = "Confiable",
        deportePrincipal = "⚽ Fútbol",
        horariosLibres = listOf(
            "Lunes 11:00 am - 01:00 pm",
            "Jueves 12:00 pm - 02:00 pm"
        )
    )

    val listaRetas = listOf(
        Reta(
            id = 1,
            deporte = "Reta de fútbol",
            icono = "⚽",
            formato = "5vs5",
            cancha = "Cancha techada UPV",
            fecha = "HOY",
            horario = "12:00 PM - 01:00 PM",
            inscritos = 8,
            cupoTotal = 10,
            organizador = "Kevin",
            repOrganizador = 5,
            estado = "Confirmado ✔️"
        ),
        Reta(
            id = 2,
            deporte = "Reta de básquet",
            icono = "🏀",
            formato = "3vs3",
            cancha = "Cancha techada UPV",
            fecha = "JUEVES",
            horario = "03:00 PM - 04:00 PM",
            inscritos = 5,
            cupoTotal = 6,
            organizador = "Luis M.",
            repOrganizador = 4,
            estado = "Confirmado ✔️"
        )
    )

    val listaHistorial = listOf(
        HistorialPartido(1, "⚽ Fútbol 10 de Septiembre", "Asiste ⭐ +1")
    )

    val jugadoresDetalle = listOf(
        JugadorInscrito(1, "Kevin (Tú)", 5),
        JugadorInscrito(2, "Luis M.", 4),
        JugadorInscrito(3, "Setién", 2),
        JugadorInscrito(4, "Jorge", 0, esNuevo = true),
        JugadorInscrito(5, "Roberto", 3),
        JugadorInscrito(6, "Diego T.", 3),
        JugadorInscrito(7, "Omar", 4),
        JugadorInscrito(8, "Josema", 5)
    )
}