package com.example.duocita.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.duocita.controller.login.RegisterViewModel
import com.example.duocita.model.User


private val Turquesa = Color(0xFF00E0D3)
private val Azul = Color(0xFF0096FF)
private val BotonTextoOscuro = Color(0xFF0A0A0A)
@Composable
fun RegisterScreen(
    onRegistrationSuccess: (User) -> Unit,
    onNavigateToLogin: () -> Unit,
    registerViewModel: RegisterViewModel = viewModel()
) {
    val state by registerViewModel.state.collectAsState()

    LaunchedEffect(state.registeredUser) {
        state.registeredUser?.let { user ->
            onRegistrationSuccess(user)
            registerViewModel.clearResult()
        }
    }


    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White
    ) { inner ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner),
            color = Color.Black,
            contentColor = Color.White
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {



                Text("Crear cuenta", style = MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(16.dp))

                // Error (si lo hay)
                state.registerError?.let { msg ->
                    Text(
                        text = msg,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(Modifier.height(8.dp))
                }

                // Email
                OutlinedTextField(
                    value = state.email,
                    onValueChange = registerViewModel::onEmailChange,
                    label = { Text("Email", color = Color.White) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedLabelColor = Turquesa,
                        unfocusedLabelColor = Color.Gray,
                        cursorColor = Turquesa,
                        focusedBorderColor = Turquesa,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(Modifier.height(12.dp))

                // Contraseña
                OutlinedTextField(
                    value = state.password,
                    onValueChange = registerViewModel::onPasswordChange,
                    label = { Text("Contraseña", color = Color.White) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedLabelColor = Turquesa,
                        unfocusedLabelColor = Color.Gray,
                        cursorColor = Turquesa,
                        focusedBorderColor = Turquesa,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(Modifier.height(20.dp))

                // Botón con degradado turquesa → azul y texto oscuro
                GradientButton(
                    text = if (state.isLoading) "Creando…" else "Crear cuenta",
                    enabled = !state.isLoading && state.email.isNotBlank() && state.password.isNotBlank(),
                    onClick = registerViewModel::register
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(22.dp),
                            color = BotonTextoOscuro
                        )
                    } else {
                        Text(
                            "Crear cuenta",
                            color = BotonTextoOscuro,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                Spacer(Modifier.height(12.dp))

                TextButton(onClick = onNavigateToLogin) {
                    Text("¿Ya tienes cuenta? Inicia sesión", color = Turquesa)
                }
            }
        }
    }
}

/** Reutilizable para Login y Register */
@Composable
private fun GradientButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit,
    content: @Composable RowScope.() -> Unit
) {
    val gradient = Brush.horizontalGradient(listOf(Turquesa, Azul))
    // Contenedor con degradado
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(brush = gradient, shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            enabled = enabled,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = BotonTextoOscuro,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = BotonTextoOscuro.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(0.dp)
        ) {
            content()
        }
    }

}
