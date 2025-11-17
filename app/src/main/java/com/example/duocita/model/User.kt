package com.example.duocita.model
import kotlinx.serialization.Serializable


@Serializable
data class User (
    val id:Long,
    val email:String,
    val role:String

){
    enum class Role{
        user,
        admin
    }
}


