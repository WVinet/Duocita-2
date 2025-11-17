package com.example.duocita.api

import androidx.room.Query
import com.example.duocita.model.Profile
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProfileApi {
    @POST("/api/profiles")
    suspend fun createProfile(@Body profile: Profile): Profile

    @GET("/api/profiles/{id}")
    suspend fun getProfile(@Path("id") id: Long) : Profile

    @PUT("/api/profiles/{id}")
    suspend fun updateProfile(@Path("id") id:Long): Profile

    @DELETE("/api/profiles/{id}")
    suspend fun deleteProfile(@Path("id") id: Long): Profile

    //Para traer otros perfiles
    //@GET("/api/profiles/discover")
    //suspend fun discoverProfiles(@Query("userId") userId: Long) : List<Profile>
}