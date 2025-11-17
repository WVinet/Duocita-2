package com.example.duocita.model

import kotlinx.serialization.Serializable


@Serializable
data class Photo (
    val id:Long,
    val displayOrder:Int
)
