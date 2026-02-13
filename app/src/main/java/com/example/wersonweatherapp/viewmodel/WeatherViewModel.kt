package com.example.wersonweatherapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wersonweatherapp.data.WeatherApi
import com.example.wersonweatherapp.model.WeatherResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

const val API_KEY = "8948c395d46cc7b1c1bcd477d7799dc3"

sealed class WeatherState {
    object Loading : WeatherState()
    data class Success(val data: WeatherResponse) : WeatherState()
    data class Error(val message: String) : WeatherState()
}

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val api: WeatherApi
) : ViewModel() {

    private val _weatherState = MutableStateFlow<WeatherState>(WeatherState.Loading)
    val weatherState: StateFlow<WeatherState> = _weatherState


    private val _searchHistory = MutableStateFlow<List<WeatherResponse>>(emptyList())
    val searchHistory: StateFlow<List<WeatherResponse>> = _searchHistory

    init {
        fetchWeather("Plaridel")
    }

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            _weatherState.value = WeatherState.Loading
            delay(1000)
            try {
                val weatherData = api.getCurrentWeather(city, API_KEY)
                if (weatherData != null) {
                    _weatherState.value = WeatherState.Success(weatherData)

                    val currentHistory = _searchHistory.value.toMutableList()
                    currentHistory.removeAll { it.name == weatherData.name }
                    currentHistory.add(0, weatherData)

                    if (currentHistory.size > 5) {
                        currentHistory.removeAt(currentHistory.size - 1)
                    }

                    _searchHistory.value = currentHistory
                } else {
                    _weatherState.value = WeatherState.Error("City not found")
                }
            } catch (e: Exception) {
                _weatherState.value = WeatherState.Error("Failed to fetch weather: ${e.message}")
            }
        }
    }

    fun removeHistoryItem(item: WeatherResponse) {
        val currentList = _searchHistory.value.toMutableList()
        currentList.remove(item)
        _searchHistory.value = currentList
    }
    fun clearHistory() {
        _searchHistory.value = emptyList()
    }
}