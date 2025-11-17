package com.example.duocita.view.screen.profileCreation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.navigation.AppScreens
import com.example.duocita.view.screen.components.IconBackComponent
import com.example.duocita.view.screen.components.NextFloatButton
import com.example.duocita.view.screen.components.OutlinedFieldComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSedeScreen(navController: NavController, vm: ProfileViewModel) {

    val state by vm.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconBackComponent(onClick = { navController.navigate(AppScreens.ProfileCreationAge.route)})
                }
            )
        },
        floatingActionButton = {
            NextFloatButton(onClick = {
                if (state.sede.isBlank()){
                    vm.setFieldError("Debes ingresar una sede para continuar.")
                    return@NextFloatButton
                }
                navController.navigate(AppScreens.ProfileCreationCareer.route)
            })
        }
    ) { innerPadding ->
        ProfileSedeBodyScreen(Modifier.padding(innerPadding), vm)
    }
}

@Composable
fun ProfileSedeBodyScreen(modifier: Modifier = Modifier, vm: ProfileViewModel){

    val state by vm.state.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(8.dp))

        Text(
            text = "Cuál es tu sede?",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(8.dp))


        OutlinedFieldComponent(
            value= state.sede,
            onValueChange = {newText -> vm.setSede(newText)},
            label = "Indica tu sede",
            placeholder = "Indica tu sede",
            modifier = Modifier.fillMaxWidth(),

            )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Esta información aparecerá en tu perfil.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (state.fieldError != null){
            Text(
                text = state.fieldError ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall

            )
        }
    }
}
