package com.example.wersonweatherapp.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String,
    val sys: Sys,
    val main: Main,
    val weather: List<WeatherInfo>,
    val dt: Long
)

data class Main(
    val temp: Double,
    val humidity: Int,
    val pressure: Int,
    val feels_like: Double
)

data class Sys(
    val country: String,
    val sunrise: Long,
    val sunset: Long
)

data class WeatherInfo(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String
)
