package com.example.repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val users: List<User> = emptyList(),
    val nameInput: String = "",  // Tracks the name field
    val emailInput: String = ""  // Tracks the email field
)

class HomeViewModel(private val repository: UserRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadUsers()
    }

    // These will now be used by the OutlinedTextFields in MainActivity
    fun onNameChange(newName: String) {
        _uiState.value = _uiState.value.copy(nameInput = newName)
    }

    fun onEmailChange(newEmail: String) {
        _uiState.value = _uiState.value.copy(emailInput = newEmail)
    }

    fun addUser() {
        val name = _uiState.value.nameInput
        val email = _uiState.value.emailInput

        if (name.isNotBlank() && email.isNotBlank()) {
            viewModelScope.launch {
                repository.addUsers(listOf(User(name, email)))
                _uiState.value = _uiState.value.copy(nameInput = "", emailInput = "")
                loadUsers()
            }
        }
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                users = repository.getUsers()
            )
        }
    }
}