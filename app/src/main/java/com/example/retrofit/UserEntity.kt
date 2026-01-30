package com.example.retrofit

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_table")
data class UserEntity(
    @PrimaryKey val username: String, // Each username must be unique
    val password: String
)