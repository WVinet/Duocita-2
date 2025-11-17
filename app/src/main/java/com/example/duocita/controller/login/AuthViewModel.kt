package com.example.duocita.controller.login

import androidx.lifecycle.ViewModel
import com.example.duocita.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


data class AuthState(val currentUser: User? = null)

class AuthViewModel : ViewModel() {
    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state.asStateFlow()

    fun setCurrentUser(user: User?) {
        _state.update { it.copy(currentUser = user) }
    }

    fun logout() {
        _state.update { AuthState(currentUser = null) }
    }
}