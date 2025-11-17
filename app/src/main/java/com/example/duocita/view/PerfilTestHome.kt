package com.example.duocita.view.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

data class PersonProfile(
    val name: String,
    val age: Int,
    val sede: String,
    val career: String,
    val about: String,
    val photoUrl: String
)

@Composable
fun HomeRandomProfile() {
    val demo = remember {
        PersonProfile(
            name = "Camila R.",
            age = 23,
            sede = "Sede Maipú",
            career = "Ing. en Informática",
            about = "Me encanta el café, las charlas largas y aprender cosas nuevas. Series, música y gym.",
            photoUrl = "https://images.pexels.com/photos/774909/pexels-photo-774909.jpeg"
        )
    }
    RandomProfileView(demo)
}

@Composable
private fun RandomProfileView(p: PersonProfile) {
    val scroll = rememberScrollState()
    var isMatched by remember { mutableStateOf(false) }
    var isNotMatched by remember { mutableStateOf(false) }

    // Estados para rating y comentario
    var rating by remember { mutableStateOf(0) }
    var comment by remember { mutableStateOf("") }
    var showThanks by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(bottom = 40.dp)
    ) {
        // ---------- IMAGEN + BOTONES ----------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3f / 4f)
        ) {
            AsyncImage(
                model = p.photoUrl,
                contentDescription = "Foto de ${p.name}",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Fila con los dos botones flotantes (❌ y ❤️)
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // ❌ NOT MATCH
                IconButton(
                    onClick = {
                        isNotMatched = !isNotMatched
                        if (isNotMatched) isMatched = false
                    },
                    modifier = Modifier
                        .size(64.dp)
                        .background(Color.Black.copy(alpha = 0.4f), CircleShape)
                        .clip(CircleShape)
                ) {
                    Icon(
                        imageVector = if (isNotMatched) Icons.Filled.Close else Icons.Outlined.Close,
                        contentDescription = "No match",
                        tint = if (isNotMatched) Color(0xFFFD2B2B) else Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                // ❤️ MATCH
                IconButton(
                    onClick = {
                        isMatched = !isMatched
                        if (isMatched) isNotMatched = false
                    },
                    modifier = Modifier
                        .size(64.dp)
                        .background(Color.Black.copy(alpha = 0.4f), CircleShape)
                        .clip(CircleShape)
                ) {
                    Icon(
                        imageVector = if (isMatched) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Dar match",
                        tint = if (isMatched) Color.Red else Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }

        // ---------- DATOS ----------
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Text(
                text = "${p.name}, ${p.age}",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${p.career} - ${p.sede}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(20.dp))
            Divider()

            SectionLabel("Sobre mí")
            SectionValue(p.about)

            Spacer(Modifier.height(20.dp))

            when {
                isMatched -> Text(
                    text = "💘 ¡Match!",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                isNotMatched -> Text(
                    text = "❌ No te interesa",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }

            Spacer(Modifier.height(30.dp))
            Divider()
            Spacer(Modifier.height(10.dp))

            //  VALORACIÓN
            Text(
                text = "⭐ Valora este perfil",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(Modifier.height(8.dp))
            RatingStars(rating = rating, onRatingChange = { rating = it })

            Spacer(Modifier.height(20.dp))

            // COMENTARIO
            OutlinedTextField(
                value = comment,
                onValueChange = { comment = it },
                label = { Text("Escribe un comentario...", color = Color.Black) },
                singleLine = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedBorderColor = Color(0xFF00E0D3),
                    unfocusedBorderColor = Color.Gray
                )
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    showThanks = true
                    comment = ""
                    rating = 0
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00E0D3),
                    contentColor = Color.Black
                ),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Enviar")
            }

            if (showThanks) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "⭐ ¡Gracias por tu opinión!",
                    color = Color(0xFF00E0D3),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
private fun RatingStars(rating: Int, onRatingChange: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        for (i in 1..5) {
            IconButton(onClick = { onRatingChange(i) }) {
                Icon(
                    imageVector = if (i <= rating) Icons.Filled.Star else Icons.Outlined.Star,
                    contentDescription = "Estrella $i",
                    tint = if (i <= rating) Color(0xFFFFD54F) else Color.Gray,
                    modifier = Modifier.size(36.dp)
                )
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
        modifier = Modifier.padding(top = 16.dp)
    )
}

@Composable
private fun SectionValue(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 6.dp)
    )
}
