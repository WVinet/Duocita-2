package com.example.duocita.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.duocita.model.Profile

@Dao
interface ProfileDao {

    @Query("SELECT * FROM profile WHERE id = :userId LIMIT 1")
    suspend fun getProfile(userId: Long = 0L): Profile?

    @Upsert
    suspend fun upsertProfile(profile: Profile)

    @Query("DELETE FROM profile WHERE id = :userId")
    suspend fun deleteProfile(userId: Long = 0L)
}