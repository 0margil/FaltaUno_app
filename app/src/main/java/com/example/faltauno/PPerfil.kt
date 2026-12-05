package com.example.faltauno

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PPerfil(
    usuario: Usuario = DatosPrueba.usuarioActual,
    onEliminarHorario: (String) -> Unit = {},
    onAgregarHorario: (String) -> Unit = {},
    onCerrarSesionClick: () -> Unit = {},
    onInicioClick: () -> Unit = {},
    onAgendaClick: () -> Unit = {}
) {
    var mostrarDialogoHorario by remember { mutableStateOf(false) }

    // vista de perfil personal alimentada por la data class usuario
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Image(
                    painter = painterResource(id = R.drawable.logo_upv),
                    contentDescription = "logos upv",
                    modifier = Modifier.height(35.dp)
                )
            }

            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👤", fontSize = 36.sp)
                Text(usuario.apodo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Matrícula: ${usuario.correo}", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("⭐ Tu Reputación Actual", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Nivel: [ ${usuario.nivel} ]", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text("Estrellas Totales: ⭐ ${usuario.reputacion}", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Progreso hacia nivel Oro", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text("${usuario.reputacion}/10", fontSize = 10.sp)
            }

            // calculo dinamico del progreso sobre 10 estrellas
            val fraccionProgreso = (usuario.reputacion / 10f).coerceIn(0f, 1f)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(Color(0xFFEEEEEE))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraccionProgreso)
                        .fillMaxHeight()
                        .background(Color(0xFFFFF000))
                )
            }
            Text("¡Sigue asistiendo a las retas para subir de nivel!", fontSize = 9.sp, color = Color.Gray)

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("⏰ Mis horarios de disponibilidad", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // lista dinamica de horarios con opcion de eliminar
            if (usuario.horariosLibres.isEmpty()) {
                Text("Sin horarios registrados", fontSize = 13.sp, color = Color.Gray)
            } else {
                usuario.horariosLibres.forEach { horario ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("[ $horario ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = "❌",
                            fontSize = 13.sp,
                            modifier = Modifier
                                .clickable { onEliminarHorario(horario) }
                                .padding(horizontal = 6.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { mostrarDialogoHorario = true },
                modifier = Modifier.align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Black)
            ) {
                Text("➕ Agregar nuevo horario", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("⚙️ Configuración", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("> Deporte Principal: [ ${usuario.deportePrincipal} ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text("> Editar Apodo", fontSize = 13.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onCerrarSesionClick,
                modifier = Modifier.align(Alignment.CenterHorizontally).height(36.dp),
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
            ) {
                Text("Cerrar sesión", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        // barra de navegacion inferior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFE0E0E0))
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onInicioClick() }
            ) {
                Text("🏠", fontSize = 20.sp)
                Text("Inicio", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onAgendaClick() }
            ) {
                Text("📅", fontSize = 20.sp)
                Text("Agenda", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👤", fontSize = 20.sp)
                Text("Perfil", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFFAFB42B))
            }
        }
    }

    // dialogo emergente para elegir dia y hora de disponibilidad
    if (mostrarDialogoHorario) {
        val dias = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes")
        val horasInicio = listOf("9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM")
        val horasFin = listOf("10:00 AM", "11:00 AM", "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM")

        var idxDia by remember { mutableStateOf(0) }
        var idxHora by remember { mutableStateOf(2) }

        AlertDialog(
            onDismissRequest = { mostrarDialogoHorario = false },
            title = { Text("Agregar horario libre", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Toca para cambiar el día:", fontSize = 12.sp, color = Color.Gray)
                    OutlinedButton(
                        onClick = { idxDia = (idxDia + 1) % dias.size },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Día: ${dias[idxDia]} ⌄", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                    Text("Toca para cambiar la hora:", fontSize = 12.sp, color = Color.Gray)
                    OutlinedButton(
                        onClick = { idxHora = (idxHora + 1) % horasInicio.size },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("${horasInicio[idxHora]} - ${horasFin[idxHora]} ⌄", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val nuevo = "${dias[idxDia]} ${horasInicio[idxHora]} - ${horasFin[idxHora]}"
                        onAgregarHorario(nuevo)
                        mostrarDialogoHorario = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
                ) {
                    Text("Guardar", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoHorario = false }) {
                    Text("Cancelar", color = Color.Black)
                }
            }
        )
    }
}

@Preview(showBackground = true, name = "6. Perfil")
@Composable
fun PreviewPerfil() { PPerfil() }