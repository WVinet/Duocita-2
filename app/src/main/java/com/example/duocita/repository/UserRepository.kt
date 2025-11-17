package com.example.duocita.repository

import com.example.duocita.dto.login.LoginRequest
import com.example.duocita.model.User
import com.example.duocita.network.RetrofitProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository {

    private val apiService= RetrofitProvider.apiService

    suspend fun login(request: LoginRequest): Result<User> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.login(request)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                // Manejo de errores HTTP (ej: 401 Unauthorized)
                Result.failure(Exception("Error de login: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            // Manejo de errores de red (ej: No hay conexión)
            Result.failure(e)
        }
    }

    suspend fun register(email: String, password: String): Result<User>  {
        return try {
            val body = mapOf("email" to email, "password" to password)
            val resp = apiService.register(body)
            if (resp.isSuccessful) {
                Result.success(resp.body()!!)
            } else {
                val msg = resp.errorBody()?.string().orEmpty()
                Result.failure(Exception(msg.ifBlank { "Error al registrar (${resp.code()})" }))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserById(id: Long): User? = try {
        val response = RetrofitProvider.apiService.getUserById(id)
        if (response.isSuccessful) {
            response.body()
        } else {
            null
        }
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }

}