package com.example.faltauno
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PDetalles(
    reta: Reta = DatosPrueba.listaRetas[0],
    jugadores: List<JugadorInscrito> = DatosPrueba.jugadoresDetalle,
    onVolverClick: () -> Unit = {},
    onCancelarClick: () -> Unit = {}
) {
    // pantalla con la informacion del objeto reta seleccionado
    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
        Text(
            "< Volver",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.clickable { onVolverClick() }
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Detalles de la reta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // resumen cargado desde la data class reta
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.Gray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("${reta.icono} ${reta.deporte} (${reta.formato})", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("📍 ${reta.cancha}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("🗓️ ${reta.fecha}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("⏰ ${reta.horario}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }

        Text("Organizador: ${reta.organizador} [⭐ ${reta.repOrganizador}]", fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(vertical = 4.dp))
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        Text("👥 Jugadores confirmados (${reta.inscritos}/${reta.cupoTotal})", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(8.dp))

        // lista de participantes desde el modelo jugadorinscrito
        jugadores.take(reta.inscritos).forEach { jugador ->
            val etiquetaNuevo = if (jugador.esNuevo) " (Nuevo)" else ""
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                Text("${jugador.numero}. ${jugador.nombre}", modifier = Modifier.width(120.dp), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text("[⭐ ${jugador.estrellas}]$etiquetaNuevo", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        // calculo de lugares vacios restantes
        val lugaresVacios = (reta.cupoTotal - reta.inscritos).coerceAtLeast(0)
        repeat(lugaresVacios) {
            Text("[ 👤 Esperando jugador... ]", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.DarkGray)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onCancelarClick,
            modifier = Modifier.fillMaxWidth(0.75f).height(45.dp).align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
        ) {
            Text("Cancelar asistencia", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

@Preview(showBackground = true, name = "8. Detalles")
@Composable
fun PreviewDetalles() { PDetalles() }