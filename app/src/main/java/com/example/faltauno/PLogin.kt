package com.example.faltauno
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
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
fun PLogin(
    onLoginClick: (String) -> Unit = {},
    onRegistroClick: () -> Unit = {}
) {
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
                onClick = { onLoginClick(email) },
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
            TextButton(onClick = onRegistroClick) {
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

@Preview(showBackground = true, name = "1. Login")
@Composable
fun PreviewLogin() { PLogin() }