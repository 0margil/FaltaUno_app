package com.example.faltauno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// actividad principal que arranca la aplicacion en el telefono
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // instancia del viewmodel que mantiene los datos vivos
            val viewModel = remember { FaltaUnoViewModel() }
            FaltaUnoApp(viewModel = viewModel)
        }
    }
}

// controlador central utilizando Navigation Compose
@Composable
fun FaltaUnoApp(viewModel: FaltaUnoViewModel) {
    // Inicializamos el controlador oficial de navegacion
    val navController = rememberNavController()
    Box(modifier = Modifier.fillMaxSize()) {
        // NavHost gestiona el historial y las rutas de las pantallas
        NavHost(navController = navController, startDestination = "login") {

            composable("login") {
                PLogin(
                    onLoginClick = { correoIngresado ->
                        viewModel.iniciarSesionEnServidor(correoIngresado) {
                            navController.navigate("inicio") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    },
                    onRegistroClick = { navController.navigate("registro1") }
                )
            }

            composable("registro1") {
                PRegistro1(
                    onSiguienteClick = { nombreIngresado, correoIngresado ->
                        viewModel.registrarUsuario(nombreIngresado, correoIngresado) {
                            navController.navigate("registro2")
                        }
                    },
                    onLoginClick = { navController.popBackStack() }
                )
            }

            composable("registro2") {
                PRegistro2(
                    onFinalizarClick = { deporteElegido, listaHorarios ->
                        viewModel.guardarHorariosUsuario(deporteElegido, listaHorarios) {
                            // Navega al inicio y limpia el historial para que no pueda retroceder al registro
                            navController.navigate("inicio") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    }
                )
            }

            composable("inicio") {
                LaunchedEffect(Unit) {
                    viewModel.cargarRetasDelServidor()
                }
                PInicial(
                    usuario = viewModel.usuarioActual,
                    retas = viewModel.listaRetas,
                    onUnirseClick = { reta ->
                        viewModel.unirseARetaEnServidor(reta) {
                            navController.navigate("detalles")
                        }
                    },
                    onCrearRetaClick = { navController.navigate("crear_reta") },
                    onAgendaClick = { navController.navigate("agenda") },
                    onPerfilClick = { navController.navigate("perfil") }
                )
            }

            composable("agenda") {
                LaunchedEffect(Unit) {
                    viewModel.cargarAgendaDelServidor()
                }
                PAgenda(
                    proximosPartidos = viewModel.misRetasAgenda,
                    historial = viewModel.miHistorialAgenda,
                    onPartidoClick = { reta ->
                        viewModel.verDetallesReta(reta)
                        navController.navigate("detalles")
                    },
                    onInicioClick = { navController.navigate("inicio") },
                    onPerfilClick = { navController.navigate("perfil") }
                )
            }

            composable("perfil") {
                PPerfil(
                    usuario = viewModel.usuarioActual,
                    onEliminarHorario = { horario -> viewModel.eliminarHorarioEnServidor(horario) },
                    onAgregarHorario = { nuevo -> viewModel.agregarHorarioEnServidor(nuevo) },
                    onCerrarSesionClick = { viewModel.mostrarPopupSesion = true },
                    onInicioClick = { navController.navigate("inicio") },
                    onAgendaClick = { navController.navigate("agenda") }
                )
            }

            composable("crear_reta") {
                PCrearReta(
                    mensajeDisponibles = viewModel.mensajeDisponibles,
                    onHorarioCambiado = { dia, hora ->
                        viewModel.consultarDisponibles(dia, hora)
                    },
                    onVolverClick = { navController.popBackStack() },
                    onPublicarClick = { deporte, cancha, horaInicio, horaFin, cupo ->
                        viewModel.publicarRetaEnServidor(deporte, cancha, horaInicio, horaFin, cupo) {
                            navController.navigate("agenda") {
                                popUpTo("inicio")
                            }
                        }
                    }
                )
            }

            composable("detalles") {
                PDetalles(
                    reta = viewModel.retaSeleccionada,
                    jugadores = viewModel.jugadoresDetalle,
                    onVolverClick = { navController.popBackStack() }, // Boton < Volver nativo
                    onCancelarClick = { viewModel.mostrarPopupCancelar = true }
                )
            }
        }

        // superposicion de los popups
        if (viewModel.mostrarPopupSesion) {
            PPopupCerrarSesion(
                onConfirmar = {
                    viewModel.confirmarCierreSesion()
                    // Borra todo el historial al cerrar sesion
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                },
                onCancelar = { viewModel.mostrarPopupSesion = false }
            )
        }

        if (viewModel.mostrarPopupCancelar) {
            PPopupCancelar(
                onConfirmar = {
                    viewModel.confirmarCancelacionAsistencia()
                    navController.popBackStack()
                },
                onVolver = { viewModel.mostrarPopupCancelar = false }
            )
        }
    }
}
