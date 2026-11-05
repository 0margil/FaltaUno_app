package com.example.faltauno
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun PPerfil(
    usuario: Usuario = DatosPrueba.usuarioActual,
    onCerrarSesionClick: () -> Unit = {},
    onInicioClick: () -> Unit = {},
    onAgendaClick: () -> Unit = {}
) {
    // vista de perfil personal alimentada por la data class usuario
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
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

            // lista de horarios obtenida del objeto usuario
            usuario.horariosLibres.forEach { horario ->
                Text("[ $horario  ❌ ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedButton(
                onClick = { /* abrir selector de horario */ },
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

            Spacer(modifier = Modifier.weight(1f))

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
}

@Preview(showBackground = true, name = "6. Perfil")
@Composable
fun PreviewPerfil() { PPerfil() }