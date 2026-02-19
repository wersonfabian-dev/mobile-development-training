package com.example.wersonweatherapp.model

import com.google.gson.annotations.SerializedName

data class Coord(
    val lon: Double,
    val lat: Double
)

data class Wind(
    val speed: Double,
    val deg: Int
)

data class Clouds(
    val all: Int
)

data class WeatherResponse(
    val name: String,
    val dt: Long,
    val timezone: Long, // ✅ Crucial for calculateIsNight to work
    val sys: Sys,
    val main: Main,
    val weather: List<WeatherInfo>,
    val coord: Coord,
    val base: String,
    val visibility: Int,
    val wind: Wind,
    val clouds: Clouds,
    val id: Int,
    val cod: Int
)

data class Main(
    val temp: Double,
    val humidity: Int,
    val pressure: Int,
    val feels_like: Double
)

data class Sys(
    val type: Int? = null,
    val id: Int? = null,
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
