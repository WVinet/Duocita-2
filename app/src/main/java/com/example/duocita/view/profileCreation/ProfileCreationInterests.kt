package com.example.duocita.view.screen.profileCreation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.navigation.AppScreens
import com.example.duocita.view.screen.components.ButtonInterestedComponent
import com.example.duocita.view.screen.components.IconBackComponent
import com.example.duocita.view.screen.components.NextFloatButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileInterestsScreen(navController: NavController, vm: ProfileViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconBackComponent(onClick = { navController.navigate(AppScreens.ProfileCreationAboutMe.route)})
                }
            )
        },
        floatingActionButton = {
            NextFloatButton(onClick = { navController.navigate(AppScreens.ProfileCreationPhotos.route) })
        }
    ) { innerPadding ->
        ProfileInterestsBodyScreen(Modifier.padding(innerPadding),vm, navController)
    }
}

@Composable
fun ProfileInterestsBodyScreen(modifier: Modifier = Modifier, vm: ProfileViewModel, navController: NavController){

    val state by vm.state.collectAsState()


    var seleccionRelacion by remember { mutableStateOf(false) }
    var seleccionAmistad by remember { mutableStateOf(false) }
    var seleccionEncuentro by remember { mutableStateOf(false) }

    var genero by remember { mutableStateOf<String?>(null) }
    val opcionesGenero = listOf("Hombre", "Mujer", "No binario")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Text(
            text = "Intereses",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
        )

        // --- Qué busco (multiopcionn) ---
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "Qué busco:",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold)
            )

            // Primera fila
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ButtonInterestedComponent(
                    text = "Relación",
                    isSelected = seleccionRelacion,
                    onClick = { seleccionRelacion = !seleccionRelacion },
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                )
                ButtonInterestedComponent(
                    text = "Amistad",
                    isSelected = seleccionAmistad,
                    onClick = { seleccionAmistad = !seleccionAmistad },
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                )
                ButtonInterestedComponent(
                    text = "Casual",
                    isSelected = seleccionEncuentro,
                    onClick = { seleccionEncuentro = !seleccionEncuentro },
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "Género:",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.SemiBold)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                opcionesGenero.forEach { opcion ->
                    ButtonInterestedComponent(
                        text = opcion,
                        isSelected = genero == opcion,
                        onClick = { genero = opcion },
                        modifier = Modifier
                            .weight(1f)
                            .height(60.dp)
                    )
                }
            }
        }

        if (state.fieldError != null) {
            Text(
                text = state.fieldError ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(Modifier.height(72.dp)) // para que no tape el FAB

        NextFloatButton(
            onClick = {
                // 1) Validar que haya al menos un tipo de interés seleccionado
                val algunoSeleccionado =
                    seleccionRelacion || seleccionAmistad || seleccionEncuentro

                if (!algunoSeleccionado) {
                    vm.setFieldError("Selecciona al menos un tipo de relación que buscas.")
                    return@NextFloatButton
                }

                // 2) Validar que haya género seleccionado
                if (genero == null) {
                    vm.setFieldError("Selecciona el género que te interesa.")
                    return@NextFloatButton
                }

                // 3) Construir un string con los intereses seleccionados
                val interesesSeleccionados = mutableListOf<String>()
                if (seleccionRelacion) interesesSeleccionados.add("Relación")
                if (seleccionAmistad) interesesSeleccionados.add("Amistad")
                if (seleccionEncuentro) interesesSeleccionados.add("Casual")

                val interesesComoTexto = interesesSeleccionados.joinToString(", ")

                // 4) Guardar en el ViewModel (campo interests)
                vm.setInterests(interesesComoTexto)

                // (Opcional: podrías guardar también el género que te interesa
                // en otro campo del VM si lo agregas a ProfileUiState más adelante)

                // 5) Limpiar error y navegar a la pantalla de fotos
                vm.setFieldError(null)
                navController.navigate(AppScreens.ProfileCreationPhotos.route)
            }
        )



    }
}
