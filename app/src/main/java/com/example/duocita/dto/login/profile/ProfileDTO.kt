package com.example.duocita.dto.login.profile

import kotlinx.serialization.Serializable

@Serializable
data class ProfileDTO(
    val name: String,
    val age: Int,
    val gender: String,
    val bio: String?,
    val interests: String?,
    val sede: String,
    val career: String
)