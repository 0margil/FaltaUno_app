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
fun PInicial(
    usuario: Usuario = DatosPrueba.usuarioActual,
    retas: List<Reta> = DatosPrueba.listaRetas,
    onUnirseClick: (Reta) -> Unit = {},
    onCrearRetaClick: () -> Unit = {},
    onAgendaClick: () -> Unit = {},
    onPerfilClick: () -> Unit = {}
) {
    var filtroSeleccionado by remember { mutableStateOf("Todos") }

    val retasFiltradas = when (filtroSeleccionado) {
        "Fútbol" -> retas.filter { it.deporte.contains("fútbol", ignoreCase = true) }
        "Básquetbol" -> retas.filter { it.deporte.contains("básquet", ignoreCase = true) }
        else -> retas
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            // logo superior a la derecha
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Image(
                    painter = painterResource(id = R.drawable.logo_upv),
                    contentDescription = "logos upv",
                    modifier = Modifier.height(35.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // saludo al usuario e indicador de reputacion
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("👤 Hola, ${usuario.apodo}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("⭐ Reputación: ${usuario.reputacion}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("Filtros:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            // botones de filtro por deporte
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { filtroSeleccionado = "Todos" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroSeleccionado == "Todos") 2.dp else 1.dp,
                        color = if (filtroSeleccionado == "Todos") Color(0xFFFFF000) else Color.Gray
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("Todos", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = { filtroSeleccionado = "Fútbol" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroSeleccionado == "Fútbol") 2.dp else 1.dp,
                        color = if (filtroSeleccionado == "Fútbol") Color(0xFFFFF000) else Color.Gray
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("⚽ Fútbol", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = { filtroSeleccionado = "Básquetbol" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroSeleccionado == "Básquetbol") 2.dp else 1.dp,
                        color = if (filtroSeleccionado == "Básquetbol") Color(0xFFFFF000) else Color.Gray
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("🏀 Básquetbol", color = Color.Black, fontWeight = FontWeight.Bold) }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Retas de hoy en la UPV:", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            // contenedor deslizable solo para las tarjetas de retas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (retasFiltradas.isEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "No hay retas disponibles para este filtro.",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                } else {
                    retasFiltradas.forEach { reta ->
                        val faltan = (reta.cupoTotal - reta.inscritos).coerceAtLeast(0)
                        val textoFaltan = when (faltan) {
                            0 -> "¡Cupo lleno!"
                            1 -> "¡Falta 1!"
                            else -> "¡Faltan $faltan!"
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { onUnirseClick(reta) },
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, Color.Gray),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("${reta.icono} ${reta.deporte} (${reta.formato})", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Text("📍 ${reta.cancha}", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text("⏰ ${reta.horario}", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Text("👥 Cupo: ${reta.inscritos}/${reta.cupoTotal} ($textoFaltan)", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { onUnirseClick(reta) },
                                    modifier = Modifier.align(Alignment.CenterHorizontally).height(36.dp),
                                    shape = RoundedCornerShape(6.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000)),
                                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp)
                                ) {
                                    Text("UNIRSE 🔥", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // boton inferior siempre visible para publicar una nueva reta
            OutlinedButton(
                onClick = onCrearRetaClick,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Black)
            ) {
                Text("➕ Crear reta", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }

        // barra de navegacion inferior con pestana inicio activa
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFE0E0E0))
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🏠", fontSize = 20.sp)
                Text("Inicio", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFFAFB42B))
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onAgendaClick() }
            ) {
                Text("📅", fontSize = 20.sp)
                Text("Agenda", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clickable { onPerfilClick() }
            ) {
                Text("👤", fontSize = 20.sp)
                Text("Perfil", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
        }
    }
}

@Preview(showBackground = true, name = "4. Inicio")
@Composable
fun PreviewInicial() { PInicial() }