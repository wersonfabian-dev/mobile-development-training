package com.example.repository

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = UserRepositoryImpl()
        val viewModel = HomeViewModel(repository)

        setContent {
            UserListScreen(viewModel)
        }
    }
}

@Composable
fun UserListScreen(viewModel: HomeViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Add New User", style = MaterialTheme.typography.titleLarge)

        // Using onNameChange here removes the "unused" warning
        OutlinedTextField(
            value = uiState.nameInput,
            onValueChange = { viewModel.onNameChange(it) },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Using onEmailChange here removes the "unused" warning
        OutlinedTextField(
            value = uiState.emailInput,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.addUser() },
            modifier = Modifier.fillMaxWidth(),
            enabled = uiState.nameInput.isNotBlank() && uiState.emailInput.isNotBlank()
        ) {
            Text("Save User")
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(uiState.users) { user ->
                UserItem(user) // This reference is now resolved below
            }
        }
    }
}

// 1. ADD THIS FUNCTION to fix "Unresolved reference 'UserItem'"
@Composable
fun UserItem(user: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.name, style = MaterialTheme.typography.bodyLarge)
            Text(text = user.email, style = MaterialTheme.typography.bodySmall)
        }
    }
}