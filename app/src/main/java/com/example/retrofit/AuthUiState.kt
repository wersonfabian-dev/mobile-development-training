package com.example.retrofit

sealed interface AuthUiState {
    object Idle : AuthUiState
    object Loading : AuthUiState
    data class Success(val data: String) : AuthUiState
    data class Error(val message: String) : AuthUiState
}