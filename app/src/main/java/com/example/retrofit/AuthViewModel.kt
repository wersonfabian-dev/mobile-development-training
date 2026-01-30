package com.example.retrofit

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.*

class AuthViewModel(private val userDao: UserDao) : ViewModel() {
    var uiState by mutableStateOf<AuthUiState>(AuthUiState.Idle)
        private set

    var loggedInUser by mutableStateOf<String?>(null)
        private set

    fun register(user: String, pass: String) {
        viewModelScope.launch {
            val result = userDao.register(UserEntity(user, pass))
            if (result == -1L) {
                uiState = AuthUiState.Error("User already exists!")
            } else {
                uiState = AuthUiState.Success("Registration successful! Try logging in.")
            }
        }
    }

    fun login(user: String, pass: String) {
        viewModelScope.launch {
            val dbUser = userDao.getUser(user)
            if (dbUser == null) {
                uiState = AuthUiState.Error("Not yet registered")
            } else if (dbUser.password != pass) {
                uiState = AuthUiState.Error("Credentials incorrect")
            } else {
                // 1. Set the loggedInUser name so the UI switches screens
                loggedInUser = user

                // 2. CALL THE API HERE (This fixes the "never used" warning)
                fetchDataFromApi()
            }
        }
    }

    private fun fetchDataFromApi() {
        viewModelScope.launch {
            uiState = AuthUiState.Loading
            try {
                // Calling the singleton client we just made
                val response = RetrofitClient.apiService.getSampleData()

                // Updating the state so the UI shows the 'title' of the todo
                uiState = AuthUiState.Success("Task for today: ${response.title}")
            } catch (e: Exception) {
                // Use 'e.message' to fix the warning and show what actually went wrong
                uiState = AuthUiState.Error("API Error: ${e.message ?: "Unknown error"}")
            }
        }
    }

    fun logout() {
        loggedInUser = null
        uiState = AuthUiState.Idle
    }
}