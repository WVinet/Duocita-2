package com.example.duocita.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.duocita.controller.chatMatch.MatchViewModel
import com.example.duocita.model.Match

private val Turquesa = Color(0xFF00E0D3)
private val TextoOscuro = Color(0xFF0A0A0A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchScreen(
    matchViewModel: MatchViewModel = viewModel(),
    onNavigateToChat: (Match) -> Unit,
    currentUserId: Long = 1L
) {
    val state by matchViewModel.state.collectAsState()

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Tus Matches") },
                colors = centerAlignedTopAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Turquesa
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(padding)
        ) {
            if (state.isLoadingMatches) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    color = Turquesa
                )
                Spacer(Modifier.height(12.dp))
            }

            state.swipeError?.let { msg ->
                ErrorBanner(texto = msg, onDismiss = { matchViewModel.loadMatches() })
                Spacer(Modifier.height(8.dp))
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.matchesList) { match ->
                    MatchItem(
                        match = match,
                        currentUserId = currentUserId,
                        onClick = { onNavigateToChat(match) }
                    )
                }
            }
        }
    }
}

@Composable
private fun MatchItem(
    match: Match,
    currentUserId: Long,
    onClick: () -> Unit
) {

    val otherUser = if (match.user1.id == currentUserId) match.user2 else match.user1
    val displayName = otherUser.email ?: "Usuario"

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Turquesa,
            contentColor = TextoOscuro
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "Toca para chatear",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF1E1E1E)
                )
            }
        }
    }
}
