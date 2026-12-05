package com.example.faltauno

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.GET

interface FaltaUnoApi {

    // Ruta hacia tu archivo registro.php (Barrera de seguridad de correo institucional)
    @FormUrlEncoded
    @POST("registro.php")
    fun registrarUsuario(
        @Field("nombre") nombre: String,
        @Field("correo") correo: String
    ): Call<Any>

    // Ruta para guardar los horarios libres del usuario desde PRegistro2
    @FormUrlEncoded
    @POST("guardar_horarios.php")
    fun guardarHorarios(
        @Field("correo") correo: String,
        @Field("horarios") horariosJson: String
    ): Call<Any>

    // Ruta hacia el filtro de Invitación Inteligente
    @FormUrlEncoded
    @POST("filtrar_horarios.php")
    fun buscarJugadoresDisponibles(
        @Field("dia") dia: String,
        @Field("hora") hora: String
    ): Call<Any>

    // Ruta para guardar una nueva reta en la tabla Retas_Canchas
    @FormUrlEncoded
    @POST("crear_reta.php")
    fun crearReta(
        @Field("correo") correo: String,
        @Field("deporte") deporte: String,
        @Field("hora_inicio") horaInicio: String,
        @Field("cupo") cupo: Int
    ): Call<Any>

    // Ruta para iniciar sesion y traer los datos reales del usuario
    @FormUrlEncoded
    @POST("login.php")
    fun iniciarSesion(
        @Field("correo") correo: String
    ): Call<Any>

    // Ruta para actualizar la reputacion (estrellas) del usuario
    @FormUrlEncoded
    @POST("actualizar_reputacion.php")
    fun actualizarReputacion(
        @Field("correo") correo: String,
        @Field("estado_asistencia") estadoAsistencia: String
    ): Call<Any>

    // Ruta para traer las retas reales de Retas_Canchas
    @GET("obtener_retas.php")
    fun obtenerRetas(): Call<Any>

    // Ruta para inscribir al usuario en Invitaciones_Asistencias
    @FormUrlEncoded
    @POST("unirse_reta.php")
    fun unirseAReta(
        @Field("correo") correo: String,
        @Field("id_reta") idReta: Int
    ): Call<Any>

    // Ruta para traer al organizador y a los jugadores confirmados de una reta
    @FormUrlEncoded
    @POST("obtener_jugadores_reta.php")
    fun obtenerJugadoresReta(
        @Field("id_reta") idReta: Int
    ): Call<Any>

    // Ruta para cargar los partidos confirmados e historial del usuario en PAgenda
    @FormUrlEncoded
    @POST("obtener_agenda.php")
    fun obtenerAgenda(
        @Field("correo") correo: String
    ): Call<Any>
}