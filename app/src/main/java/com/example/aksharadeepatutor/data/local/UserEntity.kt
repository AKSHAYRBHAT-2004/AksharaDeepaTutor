package com.example.aksharadeepatutor.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val currentStreak: Int = 0,
    val lastStudyDate: Long = 0L,
    val totalStudyTimeMinutes: Int = 0
)
