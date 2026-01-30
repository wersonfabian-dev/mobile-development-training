package com.example.retrofit

import retrofit2.http.GET

interface ApiService {
    @GET("todos/1") // This reaches jsonplaceholder.typicode.com/todos/1
    suspend fun getSampleData(): TodoItem
}