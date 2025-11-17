package com.example.duocita.view.screen.profileCreation

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.duocita.controller.profile.ProfileViewModel

@Composable
fun PhotoPickerBody2(
    modifier: Modifier = Modifier,
    navController: NavController,
    vm: ProfileViewModel
) {
    var selectedImageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    val maxPhotos = 4

    val pickMultiple = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(
            maxItems = (maxPhotos - selectedImageUris.size).coerceAtLeast(0)
        ),
        onResult = { uris ->
            val clean = uris.filterNotNull()
            val remaining = maxPhotos - selectedImageUris.size
            selectedImageUris = selectedImageUris + clean.take(remaining)
        }
    )
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ){
        Column (
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ){
            Text(
                text = "Selecciona tus fotos",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
            )
            Text(
                text = "Elige entre 1 y 4 fotos que te representen",
                style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
            )
        }


        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = modifier
                .fillMaxWidth()

        ) {

            items(selectedImageUris) { uri ->
                PhotoCard(uri = uri)
            }
            val emptySlots = maxPhotos - selectedImageUris.size
            items(emptySlots) {
                EmptyPhotoCard(
                    onClick = {
                        if (selectedImageUris.size < maxPhotos) {
                            pickMultiple.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                    }
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Estas imágenes aparecerán en tu perfil público.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

}

@Composable
fun PhotoCard(uri: Uri) {
    Card(
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
    ) {
        AsyncImage(
            model = uri,
            contentDescription = "Foto seleccionada",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun EmptyPhotoCard(onClick: () -> Unit) {
    Card(
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, Color.LightGray),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onClick() }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar foto",
                    tint = Color.Gray
                )
                Text(
                    text = "Agregar",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
