package com.example.duocita.model
import kotlinx.serialization.Serializable

@Serializable
data class Match (

    val id:Long,
    val user1: User,
    val user2: User,
    val matchDate: String

)