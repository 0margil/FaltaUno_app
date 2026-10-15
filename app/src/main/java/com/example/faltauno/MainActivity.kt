package com.example.faltauno

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PLogin() {
    // variables para almacenar las entradas de texto del usuario
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // contenedor box para superponer la interfaz sobre la imagen de fondo
    Box(modifier = Modifier.fillMaxSize()) {
        // carga de fondo de estadio ajustada al tamano total de la pantalla
        Image(
            painter = painterResource(id = R.drawable.fondo_estadio),
            contentDescription = "fondo",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        // contenedor principal para organizar los elementos de forma vertical
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            // fila para alinear el logo de la upv a la derecha
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Image(
                    painter = painterResource(id = R.drawable.logo_upv),
                    contentDescription = "logos de la upv",
                    modifier = Modifier.height(45.dp)
                )
            }
            Spacer(modifier = Modifier.height(30.dp))
            // fila para alinear horizontalmente el titulo y el icono
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "FaltaUno!",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.width(8.dp))
                Image(
                    painter = painterResource(id = R.drawable.balon),
                    contentDescription = "icono de balon",
                    modifier = Modifier.size(65.dp)
                )
            }
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Inicio de sesión",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(32.dp))
            // seccion del campo de texto para capturar el correo electronico
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Correo institucional",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Black,
                        unfocusedIndicatorColor = Color.Gray
                    ),
                    singleLine = true
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            // seccion del campo de texto para la contrasena
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Contraseña",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedIndicatorColor = Color.Black,
                        unfocusedIndicatorColor = Color.Gray
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true
                )
            }
            Spacer(modifier = Modifier.height(40.dp))
            // boton principal de accion para el inicio de sesion
            Button(
                onClick = { /* logica de autenticacion pendiente */ },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color.Black),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
            ) {
                Text(text = "Iniciar sesión", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // boton de texto que permite la navegacion hacia la creacion de cuenta
            TextButton(onClick = { /* logica de navegacion pendiente */ }) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(color = Color.Black)) {
                            append("¿No tienes cuenta? ")
                        }
                        withStyle(style = SpanStyle(color = Color(0xFF00B0FF), fontWeight = FontWeight.Bold)) {
                            append("Registrate")
                        }
                    },
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun PRegistro1() {
    // primera vista del flujo de registro para datos de la cuenta
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // barra superior con titulo pequeno y logos institucionales
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("FaltaUno!", fontSize = 22.sp, fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.width(4.dp))
                Image(
                    painter = painterResource(id = R.drawable.balon),
                    contentDescription = "balon",
                    modifier = Modifier.size(28.dp)
                )
            }
            Image(
                painter = painterResource(id = R.drawable.logo_upv),
                contentDescription = "logos upv",
                modifier = Modifier.height(35.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text("Crea tu cuenta", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Spacer(modifier = Modifier.height(24.dp))

        // formulario de captura de datos personales
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Nombre o Apodo", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = "", onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Correo institucional", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = "", onValueChange = {},
                placeholder = { Text("Ej: Matricula@upv.edu.mx", color = Color.LightGray, fontSize = 14.sp) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Contraseña", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = "", onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                visualTransformation = PasswordVisualTransformation()
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Confirmar contraseña", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = "", onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                visualTransformation = PasswordVisualTransformation()
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // boton para avanzar a la configuracion del perfil
        Button(
            onClick = { /* pasar a registro 2 */ },
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.Black),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("Siguiente", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        TextButton(onClick = { /* volver al login */ }) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(color = Color.Black)) { append("¿Ya tienes cuenta? ") }
                    withStyle(style = SpanStyle(color = Color(0xFF00B0FF))) { append("Inicia sesión") }
                },
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun PRegistro2() {
    // segunda vista de registro para deportes y horarios disponibles
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("⚙️ Configura tu perfil", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        Text("1. ¿Qué prefieres jugar?", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(12.dp))

        // tarjetas cuadradas para elegir el deporte favorito
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Card(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, Color(0xFFFFF000)),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.size(100.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("🏀", fontSize = 40.sp)
                    Text("Básquetbol", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            Card(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color.LightGray),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.size(100.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.balon),
                        contentDescription = "futbol",
                        modifier = Modifier.size(45.dp)
                    )
                    Text("Fútbol", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 1.dp, color = Color.Black)

        Text("2. ¿Cuándo estás libre?", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(12.dp))

        // botones pequenos para seleccionar el dia de la semana
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            val dias = listOf("L", "M", "M", "J", "V")
            dias.forEachIndexed { index, dia ->
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .border(
                            width = if (index == 0) 2.dp else 1.dp,
                            color = if (index == 0) Color(0xFFFFF000) else Color.LightGray,
                            shape = RoundedCornerShape(6.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(dia, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // selectores simulados para el rango de horas
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            Column {
                Text("Desde:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Box(modifier = Modifier.border(1.dp, Color.Gray, RoundedCornerShape(4.dp)).padding(8.dp)) {
                    Text("11:00 AM ⌄", fontSize = 12.sp)
                }
            }
            Column {
                Text("Hasta:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Box(modifier = Modifier.border(1.dp, Color.Gray, RoundedCornerShape(4.dp)).padding(8.dp)) {
                    Text("1:00 PM ⌄", fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // boton para guardar el bloque de horario seleccionado
        OutlinedButton(
            onClick = { /* agregar horario a la lista */ },
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Agregar horario ➕", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        Text("Tus horarios guardados:", fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(8.dp))

        // lista de horarios agregados con opcion de eliminar
        Box(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(4.dp)).padding(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Lunes 11:00 AM - 1:00 PM", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("❌", fontSize = 12.sp)
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(4.dp)).padding(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Jueves 12:00 PM - 2:00 PM", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("❌", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // boton final para concluir el registro
        Button(
            onClick = { /* guardar en bd e ir al inicio */ },
            modifier = Modifier.fillMaxWidth(0.8f).height(48.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.Black),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("FINALIZAR PERFIL", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PInicial() {
    // pantalla principal con el listado de retas activas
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
                Text("👤 Hola, Kevin", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("⭐ Reputación: 0", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            Text("Filtros:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            // botones de filtro por deporte
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(2.dp, Color(0xFFFFF000)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("Todos", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("⚽ Fútbol", color = Color.Black, fontWeight = FontWeight.Bold) }

                OutlinedButton(
                    onClick = {},
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) { Text("🏀 Básquetbol", color = Color.Black, fontWeight = FontWeight.Bold) }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Retas de hoy en la UPV:", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            // primera tarjeta de partido disponible
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("⚽ Reta de fútbol (5vs5)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("📍 Cancha techada UPV", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("⏰ 12:00 PM - 01:00 PM", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("👥 Cupo: 8/10 (¡Faltan 2!)", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { /* accion para inscribirse */ },
                        modifier = Modifier.align(Alignment.CenterHorizontally).height(36.dp),
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000)),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp)
                    ) {
                        Text("UNIRSE 🔥", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            // segunda tarjeta de partido disponible
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("⚽ Reta de básquet (3vs3)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("📍 Cancha techada UPV", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("⏰ 03:00 PM - 04:00 PM", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("👥 Cupo: 5/6 (¡Falta 1!)", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { /* accion para inscribirse */ },
                        modifier = Modifier.align(Alignment.CenterHorizontally).height(36.dp),
                        shape = RoundedCornerShape(6.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000)),
                        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp)
                    ) {
                        Text("UNIRSE 🔥", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // boton inferior para publicar una nueva reta
            OutlinedButton(
                onClick = { /* abrir formulario de creacion */ },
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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📅", fontSize = 20.sp)
                Text("Agenda", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👤", fontSize = 20.sp)
                Text("Perfil", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun PAgenda() {
    // vista para consultar partidos inscritos e historial de asistencia
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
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

            // tarjetas de eventos futuros confirmados
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("⚽ Fútbol (5vs5)", fontWeight = FontWeight.Bold)
                    Text("📍 Cancha techada UPV", fontWeight = FontWeight.Bold)
                    Text("⏰ HOY, 12:00 PM - 01:00 PM", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("[Estado: Confirmado ✔️]", fontWeight = FontWeight.Bold)
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("🏀 Básquetbol (3vs3)", fontWeight = FontWeight.Bold)
                    Text("📍 Cancha techada UPV", fontWeight = FontWeight.Bold)
                    Text("⏰ JUEVES, 04:00 PM", fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("[Estado: Confirmado ✔️]", fontWeight = FontWeight.Bold)
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 1.dp, color = Color.Black)

            Text("Partidos pasados (Historial):", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // registro de partido anterior mostrando ganancia de reputacion
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("⚽ Fútbol 10 de Septiembre", fontWeight = FontWeight.Bold)
                    Text("[Asiste ⭐ +1]", fontWeight = FontWeight.Bold)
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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🏠", fontSize = 20.sp)
                Text("Inicio", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📅", fontSize = 20.sp)
                Text("Agenda", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFFAFB42B))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👤", fontSize = 20.sp)
                Text("Perfil", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun PPerfil() {
    // vista de perfil personal, nivel de reputacion y ajustes de cuenta
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(modifier = Modifier.weight(1f).padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Image(
                    painter = painterResource(id = R.drawable.logo_upv),
                    contentDescription = "logos upv",
                    modifier = Modifier.height(35.dp)
                )
            }

            // datos de identificacion del estudiante
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("👤", fontSize = 36.sp)
                Text("Kevin S.", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Matrícula: 2530060@upv.edu.mx", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            // seccion visual del progreso de reputacion
            Text("⭐ Tu Reputación Actual", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Nivel: [ Confiable ]", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text("Estrellas Totales: ⭐ 5", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Progreso hacia nivel Oro", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Text("5/10", fontSize = 10.sp)
            }
            // barra de progreso dividida a la mitad
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(Color(0xFFEEEEEE))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .fillMaxHeight()
                        .background(Color(0xFFFFF000))
                )
            }
            Text("¡Sigue asistiendo a las retas para subir de nivel!", fontSize = 9.sp, color = Color.Gray)

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            // administracion de los bloques de horario libre
            Text("⏰ Mis horarios de disponibilidad", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("[ Lunes 11:00 am - 01:00 pm  ❌ ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("[ Jueves 12:00 pm - 02:00 pm ❌ ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { /* abrir selector de horario */ },
                modifier = Modifier.align(Alignment.CenterHorizontally),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Black)
            ) {
                Text("➕ Agregar nuevo horario", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

            // opciones adicionales de configuracion
            Text("⚙️ Configuración", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("> Deporte Principal: [ ⚽ Fútbol ]", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text("> Editar Apodo", fontSize = 13.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.weight(1f))

            // boton para desconectar la cuenta
            Button(
                onClick = { /* mostrar popup de confirmacion */ },
                modifier = Modifier.align(Alignment.CenterHorizontally).height(36.dp),
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
            ) {
                Text("Cerrar sesión", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        // barra de navegacion inferior con pestana perfil activa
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
                Text("Inicio", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Black)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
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

@Composable
fun PCrearReta() {
    // pantalla de formulario para organizar un nuevo partido
    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
        Text("< Volver", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Arma la reta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // bloque 1 seleccion de deporte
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
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        border = BorderStroke(2.dp, Color(0xFFFFF000)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(36.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                    ) { Text("⚽ Fútbol", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 13.sp) }

                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, Color.Gray),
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
                        .padding(10.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Cancha techada de básquetbol", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("⌄", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // bloque 3 seleccion de dia y horario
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
                    Column {
                        Text("Día:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box(modifier = Modifier.background(Color.White).border(1.dp, Color.Gray, RoundedCornerShape(4.dp)).padding(8.dp)) {
                            Text("Hoy ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Column {
                        Text("Desde:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box(modifier = Modifier.background(Color.White).border(1.dp, Color.Gray, RoundedCornerShape(4.dp)).padding(8.dp)) {
                            Text("12:00 PM ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Column {
                        Text("Hasta:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Box(modifier = Modifier.background(Color.White).border(1.dp, Color.Gray, RoundedCornerShape(4.dp)).padding(8.dp)) {
                            Text("01:00 PM ⌄", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // bloque 4 contador de cupo de jugadores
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
                    Box(modifier = Modifier.size(30.dp).background(Color.White).border(1.dp, Color.Gray), contentAlignment = Alignment.Center) {
                        Text("—", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("8", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(12.dp))
                    Box(modifier = Modifier.size(30.dp).background(Color.White).border(1.dp, Color.Gray), contentAlignment = Alignment.Center) {
                        Text("+", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Jugadores", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // seccion de filtro e invitacion automatica
        Text("✨ Invitación Inteligente", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Text("Según el horario elegido, hay 10 compañeros disponibles en la escuela.", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = true, onCheckedChange = {})
            Text("Enviar notificación a los disponibles", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.weight(1f))

        // boton amarillo para publicar el evento
        Button(
            onClick = { /* insertar reta en base de datos */ },
            modifier = Modifier.fillMaxWidth(0.8f).height(48.dp).align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("PUBLICAR RETA", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun PDetalles() {
    // pantalla con la informacion completa del partido y lista de inscritos
    Column(modifier = Modifier.fillMaxSize().background(Color.White).padding(16.dp)) {
        Text("< Volver", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "Detalles de la reta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        // resumen de ubicacion y horario
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.Gray),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEEEE))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("⚽ Reta de fútbol (5vs5)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("📍 Cancha techada UPV", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("🗓️ Hoy, 15 de Septiembre", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("⏰ 12:00 PM - 01:00 PM", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }

        Text("Organizador: Kevin [⭐ 5]", fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(vertical = 4.dp))
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        Text("👥 Jugadores confirmados (8/10)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(8.dp))

        // lista numerada de participantes mostrando sus estrellas de reputacion
        val jugadores = listOf(
            "1. Kevin (Tú)" to "[⭐ 5]",
            "2. Luis M." to "[⭐ 4]",
            "3. Setién" to "[⭐ 2]",
            "4. Jorge" to "[⭐ 0] (Nuevo)",
            "5. Roberto" to "[⭐ 3]",
            "6. Diego T." to "[⭐ 3]",
            "7. Omar" to "[⭐ 4]",
            "8. Josema" to "[⭐ 5]"
        )

        jugadores.forEach { (nombre, rep) ->
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                Text(nombre, modifier = Modifier.width(120.dp), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(rep, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        Text("[ 👤 Esperando jugador... ]", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.DarkGray)
        Text("[ 👤 Esperando jugador... ]", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.DarkGray)

        Spacer(modifier = Modifier.weight(1f))

        // boton para dar de baja la asistencia al partido
        Button(
            onClick = { /* abrir popup de penalizacion */ },
            modifier = Modifier.fillMaxWidth(0.75f).height(45.dp).align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
        ) {
            Text("Cancelar asistencia", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

@Composable
fun PPopupCerrarSesion() {
    // ventana emergente para confirmar la salida de la cuenta
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F5)), contentAlignment = Alignment.Center) {
        Card(
            modifier = Modifier.fillMaxWidth(0.85f).padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "¿Estas seguro de que quieres\ncerrar sesión?",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                Button(
                    onClick = { /* desconectar y volver al login */ },
                    modifier = Modifier.fillMaxWidth(0.8f),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
                ) {
                    Text("Si, cerrar sesión", color = Color.Black, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { /* cerrar popup */ },
                    modifier = Modifier.fillMaxWidth(0.8f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text("No", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PPopupCancelar() {
    // ventana emergente que advierte sobre la perdida de estrellas al cancelar tarde
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F5)), contentAlignment = Alignment.Center) {
        Card(
            modifier = Modifier.fillMaxWidth(0.9f).padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("⚠️", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("¿Cancelar asistencia?", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    "Estás a punto de cancelar tu lugar en la reta de hoy (12:00 PM - 01:00 PM).",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Start)
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)
                Text(
                    "📉 Impacto en tu reputación:\nCancelar con menos de 2 horas de anticipación restará 1 estrella (⭐) a tu perfil.",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    OutlinedButton(
                        onClick = { /* abortar cancelacion */ },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, Color.LightGray)
                    ) {
                        Text("Volver atrás", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Button(
                        onClick = { /* confirmar baja y restar punto */ },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6E6E))
                    ) {
                        Text("Sí, cancelar", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

// bloque de funciones para renderizar las previsualizaciones en el entorno de desarrollo
@Preview(showBackground = true, name = "1. Login")
@Composable
fun PreviewLogin() { PLogin() }

@Preview(showBackground = true, name = "2. Registro Parte 1")
@Composable
fun PreviewRegistro1() { PRegistro1() }

@Preview(showBackground = true, name = "3. Registro Parte 2")
@Composable
fun PreviewRegistro2() { PRegistro2() }

@Preview(showBackground = true, name = "4. Inicio")
@Composable
fun PreviewInicial() { PInicial() }

@Preview(showBackground = true, name = "5. Agenda")
@Composable
fun PreviewAgenda() { PAgenda() }

@Preview(showBackground = true, name = "6. Perfil")
@Composable
fun PreviewPerfil() { PPerfil() }

@Preview(showBackground = true, name = "7. Crear Reta")
@Composable
fun PreviewCrearReta() { PCrearReta() }

@Preview(showBackground = true, name = "8. Detalles")
@Composable
fun PreviewDetalles() { PDetalles() }

@Preview(showBackground = true, name = "9. Popup Sesion")
@Composable
fun PreviewPopupSesion() { PPopupCerrarSesion() }

@Preview(showBackground = true, name = "10. Popup Cancelar")
@Composable
fun PreviewPopupCancelar() { PPopupCancelar() }