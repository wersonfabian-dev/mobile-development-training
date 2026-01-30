package com.example.retrofit

import androidx.room.*

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun register(user: UserEntity): Long

    @Query("SELECT * FROM user_table WHERE username = :name LIMIT 1")
    suspend fun getUser(name: String): UserEntity?
}