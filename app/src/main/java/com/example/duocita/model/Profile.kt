package com.example.duocita.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "profile")
data class Profile (

    @PrimaryKey(autoGenerate = true)
    val id:Long?,
    val name:String?,
    val age:Int?,
    val gender: String?,
    val career:String?,
    val sede:String?, //revisar dsp
    val bio:String?,
    val interests: String?,
    val rating: Double?=0.0,
    val photos: List<Photo>?

)
