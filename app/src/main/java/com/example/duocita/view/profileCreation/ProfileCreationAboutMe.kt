package com.example.duocita.view.screen.profileCreation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.example.duocita.view.screen.components.IconBackComponent
import com.example.duocita.view.screen.components.NextFloatButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileAboutMeScreen(navController: NavController, vm: ProfileViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconBackComponent(onClick = { navController.navigate(AppScreens.ProfileCreationCareer.route)})
                }
            )
        },
        floatingActionButton = {
            NextFloatButton(onClick = { navController.navigate(AppScreens.ProfileCreationInterests.route) })
        }
    ) { innerPadding ->
        ProfileAboutMeBodyScreen(Modifier.padding(innerPadding), vm)
    }
}

@Composable
fun ProfileAboutMeBodyScreen(modifier: Modifier = Modifier, vm: ProfileViewModel){

    val state by vm.state.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(8.dp))

        Text(
            text = "Sobre Mí",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(8.dp))


        OutlinedTextField(
            value= state.bio,
            onValueChange = {newText -> vm.setBio(newText)},
            placeholder = {},
            modifier = Modifier.fillMaxWidth()
                .heightIn(min = 300.dp)
                .padding(top = 0.dp),
            singleLine = false,
            minLines = 2,
            maxLines = 10 //revisar
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Esta información aparecerá en tu perfil.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
