package com.example.duocita.model

import kotlinx.serialization.Serializable
import java.sql.Timestamp


@Serializable
class Message (
    val id:Long,
    val sender: User,
    val receiver: User,
    val content:String,
    val timestamp: String,
    val isRead: Boolean=false

)