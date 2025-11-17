package com.example.duocita.controller.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.duocita.dto.login.LoginRequest
import com.example.duocita.model.User
import com.example.duocita.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val loginSuccessMessage: String? = null,
    val loginError: String? = null,
    val loggedInUser: User? = null
)

class LoginViewModel : ViewModel() {

    private val _state = MutableStateFlow(LoginUiState())
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    private val userRepository = UserRepository()

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value, loginError = null) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value, loginError = null) }
    }

    fun login() {
        val s = _state.value
        if (s.email.isBlank() || s.password.isBlank()) {
            _state.update { it.copy(loginError = "El email y la contraseña no pueden estar vacíos.") }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, loginError = null, loginSuccessMessage = null) }
            val request = LoginRequest(s.email, s.password)


            userRepository.login(request).fold(
                onSuccess = { user: User ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            loggedInUser = user,
                            loginSuccessMessage = "OK"
                        )
                    }
                },
                onFailure = { exception: Throwable ->
                    _state.update { it.copy(isLoading = false, loginError = exception.message) }
                }
            )
        }
    }

    fun clearResult() {
        _state.update { it.copy(loginSuccessMessage = null, loginError = null) }
    }
}