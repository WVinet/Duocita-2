package com.example.duocita.view.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.duocita.R
import com.example.duocita.navigation.AppScreens

private val Turquesa = Color(0xFF00E0D3)
private val Azul = Color(0xFF0096FF)
private val FondoNegro = Color(0xFF000000)
private val TextoOscuro = Color(0xFF0A0A0A)

@Composable
fun WelcomeScreen(navController: NavController) {
    val gradient = Brush.horizontalGradient(listOf(Turquesa, Azul))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = FondoNegro)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Bienvenido",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(top = 26.dp)
        )


        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo DuoCita",
            modifier = Modifier
                .size(250.dp)
                .padding(top = 12.dp)
        )

        Spacer(modifier = Modifier.height(200.dp))


        Button(
            onClick = { navController.navigate(AppScreens.LoginScreen.route) },
            shape = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Turquesa,
                contentColor = TextoOscuro
            ),
            modifier = Modifier
                .width(300.dp)
                .height(60.dp)
                .border(
                    width = 3.dp,
                    color = Color.White.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(50.dp)
                )
        ) {
            Text(
                text = "Ya tengo cuenta",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        Box(
            modifier = Modifier
                .width(300.dp)
                .height(60.dp)
                .background(gradient, shape = RoundedCornerShape(50.dp))
                .border(
                    width = 3.dp,
                    color = Color.White.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(50.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            TextButton(onClick = { navController.navigate(AppScreens.RegisterScreen.route) }) {
                Text(
                    text = "Crear cuenta",
                    color = TextoOscuro,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
