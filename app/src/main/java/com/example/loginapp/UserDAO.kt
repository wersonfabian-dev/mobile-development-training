package com.example.loginapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.loginapp.data.User

@Dao
interface UserDAO {
    @Insert
    suspend fun insert(user: User)

    @Query("SELECT * FROM User")
    suspend fun getAllUsers(): List<User>
}