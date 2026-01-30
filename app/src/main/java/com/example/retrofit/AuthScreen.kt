package com.example.retrofit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun AuthScreen(viewModel: AuthViewModel) {
    // These hold what the user is typing in the boxes
    var usernameInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- 1. HEADER ---
        Text(
            text = if (viewModel.loggedInUser == null) "Welcome" else "Dashboard",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- 2. CONDITIONAL VIEW ---
        if (viewModel.loggedInUser == null) {
            // SHOW THIS IF NOT LOGGED IN
            OutlinedTextField(
                value = usernameInput,
                onValueChange = { usernameInput = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = passwordInput,
                onValueChange = { passwordInput = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = { viewModel.login(usernameInput, passwordInput) }) {
                    Text("Login")
                }
                OutlinedButton(onClick = { viewModel.register(usernameInput, passwordInput) }) {
                    Text("Register")
                }
            }
        } else {
            // SHOW THIS IF LOGGED IN
            Text("Logged in as: ${viewModel.loggedInUser}", color = Color.Blue)

            Spacer(modifier = Modifier.height(16.dp))

            // Display the data pulled from Retrofit
            when (val state = viewModel.uiState) {
                is AuthUiState.Success -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        PaddingValues(16.dp)
                        Text("API Data: ${state.data}", modifier = Modifier.padding(16.dp))
                    }
                }
                is AuthUiState.Loading -> CircularProgressIndicator()
                else -> {}
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.logout()
                    usernameInput = "" // Clear inputs on logout
                    passwordInput = ""
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text("Logout")
            }
        }

        // --- 3. ERROR MESSAGES (The "Red Text" logic) ---
        if (viewModel.uiState is AuthUiState.Error) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = (viewModel.uiState as AuthUiState.Error).message,
                color = Color.Red,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}