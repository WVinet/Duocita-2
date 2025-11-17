package com.example.duocita.view.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.duocita.R
import com.example.duocita.controller.profile.ProfileViewModel

// ---------------------------------------------------------------------
// Pantalla de Perfil
// Aquí mostramos los datos que el usuario ingresó en el flujo de creación.
// ---------------------------------------------------------------------
@Composable
fun ProfileScreen(vm: ProfileViewModel) {

    // Leemos el estado completo del perfil desde el ViewModel.
    // state contiene: name, age, sede, career, bio, interests, etc.
    val state by vm.state.collectAsState()

    // Scroll para que el contenido sea desplazable si no cabe en la pantalla.
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        // Título principal
        Text(
            text = "Tu perfil",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(Modifier.height(16.dp))

        // Foto de perfil (de momento fija, luego la podrás conectar a una URL o foto real)
        Image(
            painter = painterResource(id = R.drawable.chamo),
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(200.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.height(24.dp))

        // -----------------------------------------------------------------
        // DATOS DEL PERFIL
        // Usamos un componente reutilizable ProfileInfoRow para cada campo.
        // -----------------------------------------------------------------

        // Nombre
        ProfileInfoRow(
            label = "Nombre",
            value = state.name.ifBlank { "Sin nombre" },
            onEditClick = {
                // Aquí más adelante podrías:
                // - Navegar a la pantalla de edición de nombre
                // - Abrir un diálogo para cambiarlo
            }
        )

        // Edad
        ProfileInfoRow(
            label = "Edad",
            value = state.age?.toString() ?: "Sin edad",
            onEditClick = {
                // TODO: lógica para editar edad (por ejemplo, volver a ProfileAgeScreen)
            }
        )

        // Sede
        ProfileInfoRow(
            label = "Sede",
            value = state.sede.ifBlank { "Sin sede" },
            onEditClick = {
                // TODO: ir a pantalla de edición de sede
            }
        )

        // Carrera
        ProfileInfoRow(
            label = "Carrera",
            value = state.career.ifBlank { "Sin carrera" },
            onEditClick = {
                // TODO: ir a pantalla de edición de carrera
            }
        )

        // Intereses (lo que guardaste en vm.setInterests desde ProfileInterestsScreen)
        ProfileInfoRow(
            label = "Intereses",
            value = state.interests.ifBlank { "Sin intereses definidos" },
            onEditClick = {
                // TODO: ir a pantalla de edición de intereses
            }
        )

        // Género del usuario
        ProfileInfoRow(
            label = "Género",
            value = state.gender.ifBlank { "Sin género definido" },
            onEditClick = {
                // TODO: ir a pantalla donde eliges género
            }
        )

        // Sobre mí (bio)
        ProfileInfoRow(
            label = "Sobre mí",
            value = state.bio.ifBlank { "Aún no has escrito nada sobre ti." },
            onEditClick = {
                // TODO: abrir pantalla de AboutMe
            }
        )
    }
}

// ---------------------------------------------------------------------
// Componente reutilizable para mostrar una fila del perfil:
//  Etiqueta (ej: "Nombre") + valor (ej: "Yennie") + botón de editar.
// ---------------------------------------------------------------------
@Composable
fun ProfileInfoRow(
    label: String,
    value: String,
    onEditClick: () -> Unit = {}
) {
    Spacer(Modifier.height(12.dp))

    // Título del campo (ej: "Nombre:")
    Text(
        text = "$label:",
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(Modifier.height(4.dp))

    // Fila con valor + icono de edición
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // El valor del campo (nombre real, edad, etc.)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )

        // Botón de editar (aún sin lógica concreta)
        IconButton(onClick = onEditClick) {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Editar $label",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
