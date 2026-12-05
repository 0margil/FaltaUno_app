package com.example.faltauno

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// viewmodel central para administrar el estado y la logica de negocio
class FaltaUnoViewModel : ViewModel() {
    // mensaje dinamico que devuelve filtrar_horarios.php
    var mensajeDisponibles by mutableStateOf("Buscando compañeros disponibles...")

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

    // selecciona una reta y consulta en MariaDB sus jugadores reales (organizador + confirmados)
    fun verDetallesReta(reta: Reta) {
        retaSeleccionada = reta
        cargarJugadoresDeReta(reta.id)
    }

    fun cargarJugadoresDeReta(idReta: Int) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.obtenerJugadoresReta(idReta).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    if (body?.get("status") == "success") {
                        val raw = body["jugadores"] as? List<*> ?: emptyList<Any>()
                        val listaReal = raw.mapIndexedNotNull { index, item ->
                            val m = item as? Map<*, *> ?: return@mapIndexedNotNull null
                            val nombre = m["nombre"] as? String ?: "Jugador"
                            val correo = m["correo"] as? String ?: ""
                            val rep = (m["reputacion"] as? Number)?.toInt() ?: 0
                            val etiquetaNombre = if (correo == usuarioActual.correo) "$nombre (Tú)" else nombre
                            JugadorInscrito(
                                numero = index + 1,
                                nombre = etiquetaNombre,
                                estrellas = rep,
                                esNuevo = rep == 0
                            )
                        }
                        jugadoresDetalle.clear()
                        jugadoresDetalle.addAll(listaReal)
                        // Actualiza el contador (ej. 2/10) con la cantidad real de participantes
                        retaSeleccionada = retaSeleccionada.copy(inscritos = listaReal.size)
                    }
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error al cargar jugadores de la reta: ${t.message}")
            }
        })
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
        if (jugadoresDetalle.isNotEmpty()) {
            jugadoresDetalle[0] = JugadorInscrito(1, "${usuarioActual.apodo} (Tú)", usuarioActual.reputacion, usuarioActual.reputacion == 0)
        }
        listaRetas.add(0, nuevaReta)
    }

    // aplica la penalizacion de reputacion al cancelar asistencia
    // aplica la penalizacion de reputacion en MariaDB al cancelar asistencia
    fun confirmarCancelacionAsistencia() {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.actualizarReputacion(usuarioActual.correo, "cancelacion_tardia")
            .enqueue(object : Callback<Any> {
                override fun onResponse(call: Call<Any>, response: Response<Any>) {
                    if (response.isSuccessful) {
                        val body = response.body() as? Map<*, *>
                        val status = body?.get("status") as? String
                        if (status == "success") {
                            val userMap = body["usuario"] as? Map<*, *>
                            val repReal = (userMap?.get("reputacion") as? Number)?.toInt()
                                ?: (usuarioActual.reputacion - 1).coerceAtLeast(0)

                            usuarioActual = usuarioActual.copy(reputacion = repReal)
                            if (jugadoresDetalle.isNotEmpty()) {
                                jugadoresDetalle[0] = jugadoresDetalle[0].copy(
                                    estrellas = repReal,
                                    esNuevo = repReal == 0
                                )
                            }
                        } else {
                            Log.e("API_ERROR", "Error reputacion: ${body?.get("message")}")
                        }
                    } else {
                        Log.e("API_ERROR", "HTTP ${response.code()} en reputacion")
                    }
                    mostrarPopupCancelar = false
                }

                override fun onFailure(call: Call<Any>, t: Throwable) {
                    Log.e("API_ERROR", "Error de red en reputacion: ${t.message}")
                    mostrarPopupCancelar = false
                }
            })
    }

    // oculta el popup para que NavController ejecute la salida
    fun confirmarCierreSesion() {
        mostrarPopupSesion = false
    }

    fun registrarUsuario(
        nombre: String,
        correo: String,
        onError: (String) -> Unit = {},
        onExito: () -> Unit
    ) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.registrarUsuario(nombre, correo).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    val status = body?.get("status") as? String
                    val mensaje = body?.get("message") as? String ?: "Error desconocido"

                    if (status == "success") {
                        usuarioActual = usuarioActual.copy(
                            apodo = nombre,
                            correo = correo,
                            reputacion = 0
                        )
                        onExito()
                    } else {
                        Log.e("API_ERROR", "Registro rechazado: $mensaje")
                        onError(mensaje)
                    }
                } else {
                    Log.e("API_ERROR", "Respuesta fallida del servidor (HTTP ${response.code()})")
                    onError("Error del servidor (${response.code()})")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red o XAMPP apagado: ${t.message}")
                onError("No se pudo conectar al servidor. Verifica tu conexión.")
            }
        })
    }

    fun guardarHorariosUsuario(
        deporte: String,
        horarios: List<String>,
        onError: (String) -> Unit = {},
        onExito: () -> Unit
    ) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)
        val horariosJson = Gson().toJson(horarios)

        api.guardarHorarios(usuarioActual.correo, horariosJson).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    val status = body?.get("status") as? String
                    val mensaje = body?.get("message") as? String ?: "Error desconocido"

                    if (status == "success") {
                        usuarioActual = usuarioActual.copy(
                            deportePrincipal = deporte,
                            horariosLibres = horarios
                        )
                        onExito()
                    } else {
                        Log.e("API_ERROR", "Error al guardar horarios: $mensaje")
                        onError(mensaje)
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} al guardar horarios")
                    onError("Error del servidor (${response.code()})")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al guardar horarios: ${t.message}")
                onError("No se pudo conectar al servidor.")
            }
        })
    }
    fun consultarDisponibles(dia: String, hora: String) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)
        mensajeDisponibles = "Buscando compañeros disponibles..."

        api.buscarJugadoresDisponibles(dia, hora).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    val mensaje = body?.get("message") as? String
                    mensajeDisponibles = mensaje ?: "No se pudo leer la disponibilidad."
                } else {
                    mensajeDisponibles = "Error del servidor (${response.code()})"
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error al filtrar horarios: ${t.message}")
                mensajeDisponibles = "Sin conexión al servidor."
            }
        })
    }

    fun publicarRetaEnServidor(
        deporte: String,
        cancha: String,
        horaInicio: String,
        horaFin: String,
        cupo: Int,
        onExito: () -> Unit
    ) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.crearReta(usuarioActual.correo, deporte, horaInicio, cupo).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    val status = body?.get("status") as? String
                    if (status == "success") {
                        agregarNuevaReta(deporte, cancha, "$horaInicio - $horaFin", cupo)
                        onExito()
                    } else {
                        Log.e("API_ERROR", "Error al crear reta: ${body?.get("message")}")
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} al crear reta")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al crear reta: ${t.message}")
            }
        })
    }
    fun iniciarSesionEnServidor(correo: String, onExito: () -> Unit) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.iniciarSesion(correo.trim()).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    val status = body?.get("status") as? String
                    if (status == "success") {
                        val nombreReal = body["nombre"] as? String ?: "Usuario"
                        val correoReal = body["correo"] as? String ?: correo
                        val repReal = (body["reputacion"] as? Number)?.toInt() ?: 0
                        val horariosRaw = body["horarios"] as? List<*>
                        val horariosReales = horariosRaw?.mapNotNull { it as? String } ?: emptyList()

                        usuarioActual = usuarioActual.copy(
                            apodo = nombreReal,
                            correo = correoReal,
                            reputacion = repReal,
                            horariosLibres = horariosReales
                        )

                        // Actualiza el jugador #1 en PDetalles para quitar a "Kevin (Tú)"
                        if (jugadoresDetalle.isNotEmpty()) {
                            jugadoresDetalle[0] = JugadorInscrito(
                                numero = 1,
                                nombre = "$nombreReal (Tú)",
                                estrellas = repReal,
                                esNuevo = repReal == 0
                            )
                        }
                        onExito()
                    } else {
                        Log.e("API_ERROR", "Login fallido: ${body?.get("message")}")
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} en login")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red en login: ${t.message}")
            }
        })
    }
    fun cargarRetasDelServidor() {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.obtenerRetas().enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    if (body?.get("status") == "success") {
                        val retasRaw = body["retas"] as? List<*> ?: emptyList<Any>()
                        val nuevasRetas = retasRaw.mapNotNull { item ->
                            val m = item as? Map<*, *> ?: return@mapNotNull null
                            val deporte = m["deporte"] as? String ?: "Fútbol"
                            val esFutbol = deporte.contains("Fútbol", ignoreCase = true)
                            Reta(
                                id = (m["id"] as? Number)?.toInt() ?: 0,
                                deporte = "Reta de ${deporte.lowercase()}",
                                icono = if (esFutbol) "⚽" else "🏀",
                                formato = if (esFutbol) "5vs5" else "3vs3",
                                cancha = m["cancha"] as? String ?: "Cancha techada UPV",
                                fecha = m["fecha"] as? String ?: "HOY",
                                horario = m["horario"] as? String ?: "12:00 PM - 1:00 PM",
                                inscritos = (m["inscritos"] as? Number)?.toInt() ?: 1,
                                cupoTotal = (m["cupo_maximo"] as? Number)?.toInt() ?: 10,
                                organizador = m["organizador"] as? String ?: "Organizador",
                                repOrganizador = (m["rep_organizador"] as? Number)?.toInt() ?: 0,
                                estado = "Confirmado ✔️"
                            )
                        }
                        listaRetas.clear()
                        listaRetas.addAll(nuevasRetas)
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} al cargar retas")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al cargar retas: ${t.message}")
            }
        })
    }

    fun unirseARetaEnServidor(reta: Reta, onExito: () -> Unit) {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.unirseAReta(usuarioActual.correo, reta.id).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    if (body?.get("status") == "success") {
                        verDetallesReta(reta)
                        cargarRetasDelServidor()
                        onExito()
                    } else {
                        Log.e("API_ERROR", "Error al unirse: ${body?.get("message")}")
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} al unirse")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al unirse: ${t.message}")
            }
        })
    }
    fun agregarHorarioEnServidor(nuevoHorario: String) {
        if (usuarioActual.horariosLibres.contains(nuevoHorario)) return
        val nuevaLista = usuarioActual.horariosLibres + nuevoHorario
        actualizarHorariosEnServidor(nuevaLista)
    }

    fun eliminarHorarioEnServidor(horario: String) {
        val nuevaLista = usuarioActual.horariosLibres.filter { it != horario }
        actualizarHorariosEnServidor(nuevaLista)
    }

    private fun actualizarHorariosEnServidor(nuevaLista: List<String>) {
        // Actualiza primero en pantalla para respuesta inmediata
        usuarioActual = usuarioActual.copy(horariosLibres = nuevaLista)

        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)
        val horariosJson = Gson().toJson(nuevaLista)

        api.guardarHorarios(usuarioActual.correo, horariosJson).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (!response.isSuccessful) {
                    Log.e("API_ERROR", "HTTP ${response.code()} al actualizar horarios")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al actualizar horarios: ${t.message}")
            }
        })
    }

    val misRetasAgenda = mutableStateListOf<Reta>()
    val miHistorialAgenda = mutableStateListOf<HistorialPartido>()

    fun cargarAgendaDelServidor() {
        val api = ApiClient.retrofit.create(FaltaUnoApi::class.java)

        api.obtenerAgenda(usuarioActual.correo).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    val body = response.body() as? Map<*, *>
                    if (body?.get("status") == "success") {
                        val proximosRaw = body["proximos"] as? List<*> ?: emptyList<Any>()
                        val nuevosProximos = proximosRaw.mapNotNull { item ->
                            val m = item as? Map<*, *> ?: return@mapNotNull null
                            val deporte = m["deporte"] as? String ?: "Fútbol"
                            val esFutbol = deporte.contains("Fútbol", ignoreCase = true)
                            Reta(
                                id = (m["id"] as? Number)?.toInt() ?: 0,
                                deporte = "Reta de ${deporte.lowercase()}",
                                icono = if (esFutbol) "⚽" else "🏀",
                                formato = if (esFutbol) "5vs5" else "3vs3",
                                cancha = m["cancha"] as? String ?: "Cancha techada UPV",
                                fecha = m["fecha"] as? String ?: "HOY",
                                horario = m["horario"] as? String ?: "12:00 PM - 1:00 PM",
                                inscritos = (m["inscritos"] as? Number)?.toInt() ?: 1,
                                cupoTotal = (m["cupo_maximo"] as? Number)?.toInt() ?: 10,
                                organizador = m["organizador"] as? String ?: "Organizador",
                                repOrganizador = (m["rep_organizador"] as? Number)?.toInt() ?: 0,
                                estado = m["estado"] as? String ?: "Confirmado ✔️"
                            )
                        }
                        misRetasAgenda.clear()
                        misRetasAgenda.addAll(nuevosProximos)

                        val historialRaw = body["historial"] as? List<*> ?: emptyList<Any>()
                        val nuevoHistorial = historialRaw.mapNotNull { item ->
                            val m = item as? Map<*, *> ?: return@mapNotNull null
                            HistorialPartido(
                                id = (m["id"] as? Number)?.toInt() ?: 0,
                                titulo = m["titulo"] as? String ?: "Partido pasado",
                                impactoReputacion = m["impacto"] as? String ?: "Asiste ⭐ +1"
                            )
                        }
                        miHistorialAgenda.clear()
                        miHistorialAgenda.addAll(nuevoHistorial)
                    }
                } else {
                    Log.e("API_ERROR", "HTTP ${response.code()} al cargar agenda")
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Log.e("API_ERROR", "Error de red al cargar agenda: ${t.message}")
            }
        })
    }
}