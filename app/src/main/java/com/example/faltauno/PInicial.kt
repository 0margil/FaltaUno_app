package com.example.faltauno
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
    // estado para guardar el filtro activo y filtrar la lista de retas
    var filtroActivo by remember { mutableStateOf("Todos") }

    val retasFiltradas = when (filtroActivo) {
        "Fútbol" -> retas.filter { it.deporte.contains("fútbol", ignoreCase = true) }
        "Básquetbol" -> retas.filter { it.deporte.contains("básquet", ignoreCase = true) }
        else -> retas
    }

    // pantalla principal con el listado dinamico de retas activas
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Image(
                    painter = painterResource(id = R.drawable.logo_upv),
                    contentDescription = "logos upv",
                    modifier = Modifier.height(35.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // saludo al usuario e indicador de reputacion desde el modelo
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
            // botones de filtro interactivos que resaltan el deporte elegido
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { filtroActivo = "Todos" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroActivo == "Todos") 2.dp else 1.dp,
                        color = if (filtroActivo == "Todos") Color(0xFFFFF000) else Color.Gray
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (filtroActivo == "Todos") Color(0xFFFFFDE7) else Color.Transparent
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("Todos", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = { filtroActivo = "Fútbol" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroActivo == "Fútbol") 2.dp else 1.dp,
                        color = if (filtroActivo == "Fútbol") Color(0xFFFFF000) else Color.Gray
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (filtroActivo == "Fútbol") Color(0xFFFFFDE7) else Color.Transparent
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("⚽ Fútbol", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = { filtroActivo = "Básquetbol" },
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(
                        width = if (filtroActivo == "Básquetbol") 2.dp else 1.dp,
                        color = if (filtroActivo == "Básquetbol") Color(0xFFFFF000) else Color.Gray
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (filtroActivo == "Básquetbol") Color(0xFFFFFDE7) else Color.Transparent
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("🏀 Básquetbol", color = Color.Black, fontWeight = FontWeight.Bold) }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Retas de hoy en la UPV:", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            // generacion dinamica de tarjetas segun el filtro seleccionado
            retasFiltradas.forEach { reta ->
                val faltan = reta.cupoTotal - reta.inscritos
                val textoFaltan = if (faltan == 1) "¡Falta 1!" else "¡Faltan $faltan!"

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

            Spacer(modifier = Modifier.weight(1f))

            OutlinedButton(
                onClick = onCrearRetaClick,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Black)
            ) {
                Text("➕ Crear reta", color = Color.Black, fontWeight = FontWeight.Bold)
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