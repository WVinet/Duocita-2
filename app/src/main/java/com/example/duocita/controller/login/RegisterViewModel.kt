package com.example.duocita.controller.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.duocita.model.User
import com.example.duocita.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val registeredUser: User? = null,
    val registerError: String? = null
)

class RegisterViewModel : ViewModel() {

    private val _state = MutableStateFlow(RegisterUiState())
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()


    private val userRepository = UserRepository()

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value, registerError = null) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value, registerError = null) }
    }

    fun register() {
        val s = _state.value
        if (s.email.isBlank() || s.password.isBlank()) {
            _state.update { it.copy(registerError = "Completa email y contraseña.") }
            return
        }

        if (!s.email.endsWith("@duocuc.cl", ignoreCase = true)) {
            _state.update { it.copy(registerError = "El correo debe ser @duocuc.cl") }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, registerError = null, registeredUser = null) }

            userRepository.register(s.email, s.password).fold(
                onSuccess = { user ->
                    _state.update { it.copy(isLoading = false, registeredUser = user) }
                },
                onFailure = { exception ->
                    _state.update { it.copy(isLoading = false, registerError = exception.message) }
                }
            )
        }
    }

    fun clearResult() {
        _state.update { it.copy(registeredUser = null, registerError = null) }
    }
}
