package com.example.duocita.repository

import com.example.duocita.model.Match
import com.example.duocita.model.Profile
import com.example.duocita.network.RetrofitProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object MatchRepository {
    private val apiService = RetrofitProvider.apiService

    suspend fun getProfilesToSwipe(currentUserId: Long): Result<List<Profile>> =
        withContext(Dispatchers.IO) {
            try {
                val response = apiService.getProfilesToSwipe(currentUserId)
                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Error al obtener perfiles: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    suspend fun likeProfile(currentUserId: Long, targetUserId: Long): Result<String> =
        withContext(Dispatchers.IO) {
            try {
                val response = apiService.likeProfile(targetUserId, currentUserId)
                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Error al dar Like: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    suspend fun getMyMatches(currentUserId: Long): Result<List<Match>> =
        withContext(Dispatchers.IO) {
            try {
                val response = apiService.getMyMatches(currentUserId)
                if (response.isSuccessful && response.body() != null) {
                    Result.success(response.body()!!)
                } else {
                    Result.failure(Exception("Error al obtener Matches: ${response.code()} ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
}