package com.example.duocita.controller.chatMatch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.duocita.api.ChatService
import com.example.duocita.model.Message
import com.example.duocita.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatUiState(
    val messages: List<Message> = emptyList(),
    val messageInput: String = "",
    val isConnecting: Boolean = false,
    val isConnected: Boolean = false,
    val chatError: String? = null,
    val targetUserId: Long? = null,
    val currentUserId: Long? = null,
    val otherUserName: String? = null
)

class ChatViewModel : ViewModel() {

    private val _state = MutableStateFlow(ChatUiState())
    val state: StateFlow<ChatUiState> = _state.asStateFlow()


    private val chatService = ChatService(wsUrl = "ws://10.0.2.2:8080/websocket")

    private val currentUserId: Long = 1L




    fun connect(targetUserId: Long) {
        _state.update { it.copy(isConnecting = true, chatError = null, targetUserId = targetUserId) }

        chatService.connect(
            onMessageReceived = { msg -> addIncomingMessage(msg) },
            onError = { err ->
                _state.update { it.copy(isConnecting = false, isConnected = false, chatError = err) }
            }
        )


        _state.update { it.copy(isConnecting = false, isConnected = true) }
    }


    fun sendMessage() {
        val s = _state.value
        val text = s.messageInput.trim()
        val targetId = s.targetUserId
        if (text.isBlank() || targetId == null) return

        val outgoing = Message(
            id = 0L,
            sender = User(id = currentUserId, email = "", role = "USER"),
            receiver = User(id = targetId, email = "", role = "USER"),
            content = text,
            timestamp = System.currentTimeMillis().toString()
        )


        _state.update { it.copy(messageInput = "") }

        viewModelScope.launch(Dispatchers.IO) {
            chatService.sendMessage(outgoing) { err ->

                _state.update { it.copy(messageInput = text, chatError = err) }
            }
        }


        _state.update { st -> st.copy(messages = st.messages + outgoing) }
    }

    fun onMessageInputChange(value: String) {
        _state.update { it.copy(messageInput = value) }
    }

    fun clearError() {
        _state.update { it.copy(chatError = null) }
    }


    fun disconnect() {
        chatService.disconnect()
        _state.update { it.copy(isConnected = false) }
    }



    private fun addIncomingMessage(msg: Message) {
        _state.update { st -> st.copy(messages = st.messages + msg) }
    }

    override fun onCleared() {
        chatService.disconnect()
        super.onCleared()
    }
}
