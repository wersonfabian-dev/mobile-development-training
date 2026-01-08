package com.example.loginapp

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.loginapp.data.User


@Database(entities = [User::class], version=1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDao(): UserDAO
}