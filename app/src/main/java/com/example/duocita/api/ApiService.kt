package com.example.duocita.api

import com.example.duocita.dto.login.LoginRequest
import com.example.duocita.dto.login.profile.ProfileDTO
import com.example.duocita.model.Match
import com.example.duocita.model.Message
import com.example.duocita.model.Profile
import com.example.duocita.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {


    @POST("/api/users/login")
    suspend fun login(@Body request: LoginRequest): Response<User>

    @GET("/api/profiles/{userId}")
    suspend fun getProfile(@Path("userId") userId: Long): Response<Profile>

    @GET("api/users/{id}")
    suspend fun getUserById(@Path("id") id: Long): Response<User>
    @GET("/api/matches/swipe/{userId}")
    suspend fun getProfilesToSwipe(@Path("userId") userId: Long): Response<List<Profile>>

    @PUT("/api/profiles/{userId}")
    suspend fun updateProfile(
        @Path("userId") userId: Long,
        @Body request: ProfileDTO
    ): Response<Profile>


    @POST("/api/users/register")
    suspend fun register(@Body body: Map<String, String>): Response<User>


    @POST("/api/interactions/like/{targetUserId}")
    suspend fun likeProfile(
        @Path("targetUserId") targetUserId: Long,
        @Query("currentUserId") currentUserId: Long
    ): Response<String> // Devuelve "Match!" o "Liked"


    @POST("/api/interactions/dislike/{targetUserId}")
    suspend fun dislikeProfile(
        @Path("targetUserId") targetUserId: Long,
        @Query("currentUserId") currentUserId: Long
    ): Response<String> // Devuelve "Disliked"


    @GET("/api/interactions/matches")
    suspend fun getMyMatches(
        @Query("currentUserId") currentUserId: Long
    ): Response<List<Match>>


    @GET("/api/messages/conversation")
    suspend fun getConversation(
        @Query("user1Id") user1Id: Long,
        @Query("user2Id") user2Id: Long
    ): Response<List<Message>>


    @POST("/api/messages/{receiverId}")
    suspend fun sendMessageRest(
        @Path("receiverId") receiverId: Long,
        @Query("senderId") senderId: Long,
        @Body content: String
    ): Response<Message>



    //perfil
    @POST("api/profiles")
    suspend fun createProfile(@Body profile: Profile): Profile

    @GET("profiles")
    suspend fun getProfiles(): List<Profile>

    @GET("profile/{id}")
    suspend fun getProfile(@Path("id") id:String): Profile




}