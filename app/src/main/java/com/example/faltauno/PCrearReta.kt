package com.example.faltauno

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PCrearReta(
    mensajeDisponibles: String = "Según el horario elegido, hay 0 compañeros disponibles en la escuela.",
    onHorarioCambiado: (dia: String, hora: String) -> Unit = { _, _ -> },
    onVolverClick: () -> Unit = {},
    onPublicarClick: (deporte: String, cancha: String, horaInicio: String, horaFin: String, cupo: Int) -> Unit = { _, _, _, _, _ -> }
) {
    var deporteElegido by remember { mutableStateOf("Fútbol") }
    var canchaElegida by remember { mutableStateOf("Cancha techada UPV") }
    var cupoJugadores by remember { mutableIntStateOf(8) }
    var notificarDisponibles by remember { mutableStateOf(true) }

    val listaDias = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes")
    val listaHoras = listOf(
        "7:00 AM", "8:00 AM", "9:00 AM", "10:00 AM", "11:00 AM",
        "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM",
        "5:00 PM", "6:00 PM", "7:00 PM", "8:00 PM"
    )

    var diaElegido by remember { mutableStateOf("Lunes") }
    var horaDesde by remember { mutableStateOf("11:00 AM") }
    var horaHasta by remember { mutableStateOf("1:00 PM") }

    var expandirDia by remember { mutableStateOf(false) }
    var expandirDesde by remember { mutableStateOf(false) }
    var expandirHasta by remember { mutableStateOf(false) }

    // Consulta automaticamente a filtrar_horarios.php al abrir la pantalla o cambiar dia/hora
    LaunchedEffect(diaElegido, horaDesde) {
        onHorarioCambiado(diaElegido, horaDesde)
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
        Text(
            "< Volver",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.clickable { onVolverClick() }
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Arma la reta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // bloque 1 seleccion interactiva de deporte
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("1. ¿Qué prefieres jugar?", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    val esFutbol = deporteElegido == "Fútbol"
                    Button(
                        onClick = { deporteElegido = "Fútbol" },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (esFutbol) Color(0xFFFFFDE7) else Color.White
                        ),
                        border = BorderStroke(
                            width = if (esFutbol) 2.dp else 1.dp,
                            color = if (esFutbol) Color(0xFFFFF000) else Color.Gray
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(36.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                    ) { Text("⚽ Fútbol", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 13.sp) }

                    val esBasquet = deporteElegido == "Básquetbol"
                    Button(
                        onClick = { deporteElegido = "Básquetbol" },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (esBasquet) Color(0xFFFFFDE7) else Color.White
                        ),
                        border = BorderStroke(
                            width = if (esBasquet) 2.dp else 1.dp,
                            color = if (esBasquet) Color(0xFFFFF000) else Color.Gray
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(36.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                    ) { Text("🏀 Básquetbol", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 13.sp) }
                }
            }
        }

        // bloque 2 seleccion de cancha
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("2. ¿Dónde?", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(6.dp))
                        .border(1.dp, Color.Gray, RoundedCornerShape(6.dp))
                        .clickable {
                            canchaElegida = if (canchaElegida == "Cancha techada UPV") {
                                "Cancha de pasto UPV"
                            } else {
                                "Cancha techada UPV"
                            }
                        }
                        .padding(10.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(canchaElegida, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("⌄", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // bloque 3 seleccion interactiva de dia y horario
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("3. ¿Cuándo?", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    // Selector de Dia
                    Column {
                        Text("Día:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box {
                            Box(
                                modifier = Modifier
                                    .background(Color.White)
                                    .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                                    .clickable { expandirDia = true }
                                    .padding(8.dp)
                            ) {
                                Text("$diaElegido ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            DropdownMenu(expanded = expandirDia, onDismissRequest = { expandirDia = false }) {
                                listaDias.forEach { dia ->
                                    DropdownMenuItem(
                                        text = { Text(dia) },
                                        onClick = {
                                            diaElegido = dia
                                            expandirDia = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Selector Desde
                    Column {
                        Text("Desde:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box {
                            Box(
                                modifier = Modifier
                                    .background(Color.White)
                                    .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                                    .clickable { expandirDesde = true }
                                    .padding(8.dp)
                            ) {
                                Text("$horaDesde ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            DropdownMenu(expanded = expandirDesde, onDismissRequest = { expandirDesde = false }) {
                                listaHoras.forEach { hora ->
                                    DropdownMenuItem(
                                        text = { Text(hora) },
                                        onClick = {
                                            horaDesde = hora
                                            expandirDesde = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Selector Hasta
                    Column {
                        Text("Hasta:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box {
                            Box(
                                modifier = Modifier
                                    .background(Color.White)
                                    .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                                    .clickable { expandirHasta = true }
                                    .padding(8.dp)
                            ) {
                                Text("$horaHasta ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            DropdownMenu(expanded = expandirHasta, onDismissRequest = { expandirHasta = false }) {
                                listaHoras.forEach { hora ->
                                    DropdownMenuItem(
                                        text = { Text(hora) },
                                        onClick = {
                                            horaHasta = hora
                                            expandirHasta = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // bloque 4 contador interactivo de cupo
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF2F2F2))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("4. ¿Cuántos faltan? (Cupo)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .background(Color.White)
                            .border(1.dp, Color.Gray)
                            .clickable { if (cupoJugadores > 2) cupoJugadores-- },
                        contentAlignment = Alignment.Center
                    ) { Text("—", fontWeight = FontWeight.Bold) }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("$cupoJugadores", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .background(Color.White)
                            .border(1.dp, Color.Gray)
                            .clickable { if (cupoJugadores < 22) cupoJugadores++ },
                        contentAlignment = Alignment.Center
                    ) { Text("+", fontWeight = FontWeight.Bold) }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Jugadores", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // Invitacion inteligente conectada a filtrar_horarios.php
        Text("✨ Invitación Inteligente", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Text(mensajeDisponibles, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable { notificarDisponibles = !notificarDisponibles }
        ) {
            Checkbox(
                checked = notificarDisponibles,
                onCheckedChange = { notificarDisponibles = it }
            )
            Text("Enviar notificación a los disponibles", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                onPublicarClick(deporteElegido, canchaElegida, horaDesde, horaHasta, cupoJugadores)
            },
            modifier = Modifier.fillMaxWidth(0.8f).height(48.dp).align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("PUBLICAR RETA", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true, name = "7. Crear Reta")
@Composable
fun PreviewCrearReta() { PCrearReta() }