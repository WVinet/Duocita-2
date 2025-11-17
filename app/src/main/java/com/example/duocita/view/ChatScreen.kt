package com.example.duocita.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.duocita.controller.chatMatch.ChatViewModel
import com.example.duocita.model.Message

private val Turquesa = Color(0xFF00E0D3)
private val Azul = Color(0xFF0096FF)
private val Amarillo = Color(0xFFFFD54F)
private val TextoOscuro = Color(0xFF0A0A0A)
private val FondoNegro = Color.Black

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    targetUserId: Long,
    chatViewModel: ChatViewModel = viewModel()
) {
    val state by chatViewModel.state.collectAsState()


    val otherUserName = "Usuario $targetUserId"


    LaunchedEffect(targetUserId) { chatViewModel.connect(targetUserId) }
    DisposableEffect(Unit) { onDispose { chatViewModel.disconnect() } }


    Scaffold(
        containerColor = FondoNegro,
        contentColor = Color.White,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(otherUserName) },
                colors = centerAlignedTopAppBarColors(
                    containerColor = FondoNegro,
                    titleContentColor = Turquesa,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            MessageInput(
                value = state.messageInput,
                onValueChange = chatViewModel::onMessageInputChange,
                onSend = chatViewModel::sendMessage
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 12.dp),
            reverseLayout = true
        ) {
            items(state.messages) { message ->

                val isCurrentUser = message.sender.id == (state.currentUserId ?: 1L)
                MessageBubble(message = message, isCurrentUser = isCurrentUser)
            }
            item { Spacer(Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun MessageBubble(message: Message, isCurrentUser: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (isCurrentUser) Arrangement.End else Arrangement.Start
    ) {
        val bubbleColor = if (isCurrentUser) Turquesa else Amarillo
        val textColor = if (isCurrentUser) TextoOscuro else TextoOscuro

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = bubbleColor,
                contentColor = textColor
            )
        ) {
            Text(
                text = message.content,
                modifier = Modifier.padding(10.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun MessageInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(FondoNegro)
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = value,
                onValueChange = { onValueChange(it) },
                label = { Text("Mensaje", color = Color.White) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                modifier = Modifier.weight(1f),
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

            Spacer(modifier = Modifier.width(10.dp))


            val gradient = Brush.horizontalGradient(listOf(Turquesa, Azul))
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(gradient, RoundedCornerShape(12.dp))
                    .clickable(onClick = onSend),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Send,
                    contentDescription = "Enviar",
                    tint = TextoOscuro
                )
            }
        }
    }
}
