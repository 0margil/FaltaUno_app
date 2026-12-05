package com.example.faltauno
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PRegistro1(
    onSiguienteClick: (String, String) -> Unit = {_, _ -> }, // Línea modificada por Setien
    onLoginClick: () -> Unit = {}
) {
    // variables locales para que los campos sean interactivos al probar el apk
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var passConfirm by remember { mutableStateOf("") }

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
                value = nombre, onValueChange = { nombre = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Correo institucional", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = correo, onValueChange = { correo = it },
                placeholder = { Text("Ej: Matricula@upv.edu.mx", color = Color.LightGray, fontSize = 14.sp) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Contraseña", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = pass, onValueChange = { pass = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(12.dp))

            Text("Confirmar contraseña", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            OutlinedTextField(
                value = passConfirm, onValueChange = { passConfirm = it },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // boton para avanzar a la configuracion del perfil
        Button(
            onClick = {onSiguienteClick(nombre, correo) }, //Línea modificada por Setien
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.Black),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("Siguiente", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        TextButton(onClick = onLoginClick) {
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
fun PRegistro2(
    onFinalizarClick: (String, List<String>) -> Unit = { _, _ -> }
) {
    // estados interactivos para seleccionar deporte, dia, horas y gestionar horarios
    var deporteSeleccionado by remember { mutableStateOf("Básquetbol") }
    var diaIndexSeleccionado by remember { mutableIntStateOf(0) }
    val nombresDias = listOf("Lunes", "Martes", "Miércoles", "Jueves", "Viernes")

    val listaHoras = listOf(
        "7:00 AM", "8:00 AM", "9:00 AM", "10:00 AM", "11:00 AM",
        "12:00 PM", "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM",
        "5:00 PM", "6:00 PM", "7:00 PM", "8:00 PM"
    )
    var horaDesde by remember { mutableStateOf("11:00 AM") }
    var horaHasta by remember { mutableStateOf("1:00 PM") }
    var expandirDesde by remember { mutableStateOf(false) }
    var expandirHasta by remember { mutableStateOf(false) }

    val horariosGuardados = remember {
        mutableStateListOf(
            "Lunes 11:00 AM - 1:00 PM",
            "Jueves 12:00 PM - 2:00 PM"
        )
    }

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

        // tarjetas interactivas que cambian de borde al ser seleccionadas
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            val esBasquet = deporteSeleccionado == "Básquetbol"
            Card(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    width = if (esBasquet) 3.dp else 1.dp,
                    color = if (esBasquet) Color(0xFFFFF000) else Color.LightGray
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (esBasquet) Color(0xFFFFFDE7) else Color.White
                ),
                modifier = Modifier
                    .size(100.dp)
                    .clickable { deporteSeleccionado = "Básquetbol" }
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

            val esFutbol = deporteSeleccionado == "Fútbol"
            Card(
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    width = if (esFutbol) 3.dp else 1.dp,
                    color = if (esFutbol) Color(0xFFFFF000) else Color.LightGray
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (esFutbol) Color(0xFFFFFDE7) else Color.White
                ),
                modifier = Modifier
                    .size(100.dp)
                    .clickable { deporteSeleccionado = "Fútbol" }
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

        // botones interactivos para elegir el dia de la semana
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            val dias = listOf("L", "M", "M", "J", "V")
            dias.forEachIndexed { index, dia ->
                val seleccionado = index == diaIndexSeleccionado
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            color = if (seleccionado) Color(0xFFFFFDE7) else Color.Transparent,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .border(
                            width = if (seleccionado) 2.dp else 1.dp,
                            color = if (seleccionado) Color(0xFFFFF000) else Color.LightGray,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable { diaIndexSeleccionado = index },
                    contentAlignment = Alignment.Center
                ) {
                    Text(dia, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // selectores desplegables reales para el rango de horas
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            Column {
                Text("Desde:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Box {
                    Box(
                        modifier = Modifier
                            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                            .clickable { expandirDesde = true }
                            .padding(8.dp)
                    ) {
                        Text("$horaDesde ⌄", fontSize = 12.sp)
                    }
                    DropdownMenu(
                        expanded = expandirDesde,
                        onDismissRequest = { expandirDesde = false }
                    ) {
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

            Column {
                Text("Hasta:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Box {
                    Box(
                        modifier = Modifier
                            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
                            .clickable { expandirHasta = true }
                            .padding(8.dp)
                    ) {
                        Text("$horaHasta ⌄", fontSize = 12.sp)
                    }
                    DropdownMenu(
                        expanded = expandirHasta,
                        onDismissRequest = { expandirHasta = false }
                    ) {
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

        Spacer(modifier = Modifier.height(16.dp))

        // boton que agrega dinamicamente el dia y rango seleccionado a la lista inferior
        OutlinedButton(
            onClick = {
                val nuevoHorario = "${nombresDias[diaIndexSeleccionado]} $horaDesde - $horaHasta"
                if (!horariosGuardados.contains(nuevoHorario)) {
                    horariosGuardados.add(nuevoHorario)
                }
            },
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Agregar horario ➕", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 1.dp, color = Color.Black)

        Text("Tus horarios guardados:", fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(8.dp))

        // lista dinamica de horarios con boton funcional para eliminarlos
        horariosGuardados.forEach { horario ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp)
                    .border(1.dp, Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(8.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(horario, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text(
                        text = "❌",
                        fontSize = 12.sp,
                        modifier = Modifier.clickable { horariosGuardados.remove(horario) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // boton final que envia el deporte y los horarios al ViewModel
        Button(
            onClick = { onFinalizarClick(deporteSeleccionado, horariosGuardados.toList()) },
            modifier = Modifier.fillMaxWidth(0.8f).height(48.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.Black),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFF000))
        ) {
            Text("FINALIZAR PERFIL", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true, name = "2. Registro Parte 1")
@Composable
fun PreviewRegistro1() { PRegistro1() }

@Preview(showBackground = true, name = "3. Registro Parte 2")
@Composable
fun PreviewRegistro2() { PRegistro2() }