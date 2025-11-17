package com.example.duocita.view.screen.profileCreation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.navigation.AppScreens
import com.example.duocita.view.screen.components.IconBackComponent
import com.example.duocita.view.screen.components.NextFloatButton
import java.time.Instant
import java.time.LocalDate
import java.time.Period
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileAgeScreen(navController: NavController, vm: ProfileViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconBackComponent(onClick = {
                        navController.navigate(AppScreens.ProfileCreationName.route)
                    })
                }
            )
        },

        floatingActionButton = {
             NextFloatButton(onClick = { })
         }
    ) { innerPadding ->
        ProfileAgeBodyScreen(Modifier.padding(innerPadding), vm, navController)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileAgeBodyScreen(
    modifier: Modifier = Modifier,
    vm: ProfileViewModel,
    navController: NavController
) {

    val state by vm.state.collectAsState()

    var showDatePicker by remember { mutableStateOf(false) }
    var birthDateString by remember { mutableStateOf("") }
    var ageError by remember { mutableStateOf<String?>(null) }
    val datePickerState = rememberDatePickerState()

    val ageText = when {
        birthDateString.isNotBlank() -> birthDateString
        state.age != null           -> "${state.age} años"
        else                        -> ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(Modifier.height(8.dp))

        Text(
            text = "Cual es tu edad?",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = ageText,
            onValueChange = { /* no dejamos escribir directamente */ },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker = true },
            label = { Text("Fecha de nacimiento") },
            leadingIcon = {
                IconButton(onClick = { showDatePicker = true }) {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "Seleccionar fecha de nacimiento"
                    )
                }
            },
            readOnly = true,
            singleLine = true
        )

        Spacer(Modifier.height(12.dp))
        Text(
            text = "Debes tener 18 años o más.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (ageError != null) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = ageError ?: "",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(Modifier.height(24.dp))

        // ÚNICO botón "Siguiente"
        NextFloatButton(
            onClick = {
                val currentAge = state.age ?: 0
                if (currentAge < 18) {
                    ageError = "Debes tener 18 años o más para continuar."
                    return@NextFloatButton
                }

                ageError = null
                navController.navigate(AppScreens.ProfileCreationSede.route)
            }
        )
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis

                        if (millis != null) {
                            val birthDate = Instant
                                .ofEpochMilli(millis)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()

                            val today = LocalDate.now()
                            val age = Period.between(birthDate, today).years

                            vm.setAgeStr(age.toString())

                            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
                            birthDateString = birthDate.format(formatter)

                            ageError = null
                        }

                        showDatePicker = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
