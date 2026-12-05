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
import androidx.compose.runtime.Composable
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
fun PAgenda(
    proximosPartidos: List<Reta> = DatosPrueba.listaRetas,
    historial: List<HistorialPartido> = DatosPrueba.listaHistorial,
    onPartidoClick: (Reta) -> Unit = {},
    onInicioClick: () -> Unit = {},
    onPerfilClick: () -> Unit = {}
) {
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
            Text("🗓️ Mi agenda de retas", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("Próximos partidos confirmados:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            if (proximosPartidos.isEmpty()) {
                Text("Aún no tienes partidos confirmados.", fontSize = 13.sp, color = Color.Gray)
            } else {
                proximosPartidos.forEach { reta ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { onPartidoClick(reta) },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color.Gray),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("${reta.icono} ${reta.deporte} (${reta.formato})", fontWeight = FontWeight.Bold)
                            Text("📍 ${reta.cancha}", fontWeight = FontWeight.Bold)
                            Text("⏰ ${reta.fecha}, ${reta.horario}", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("[Estado: ${reta.estado}]", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 1.dp, color = Color.Black)

            Text("Partidos pasados (Historial):", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            if (historial.isEmpty()) {
                Text("Sin partidos pasados todavía.", fontSize = 13.sp, color = Color.Gray)
            } else {
                historial.forEach { partido ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color.Gray),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(partido.titulo, fontWeight = FontWeight.Bold)
                            Text("[${partido.impactoReputacion}]", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // barra de navegacion inferior con pestana agenda activa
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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📅", fontSize = 20.sp)
                Text("Agenda", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFFAFB42B))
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

@Preview(showBackground = true, name = "5. Agenda")
@Composable
fun PreviewAgenda() { PAgenda() }