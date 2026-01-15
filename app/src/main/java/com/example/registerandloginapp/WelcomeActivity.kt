package com.example.registerandloginapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.registerandloginapp.databinding.ActivityWelcomeBinding
class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Retrieve the data passed from LoginActivity
        // We use the same key "USER_NAME" we used in the intent.putExtra
        val username = intent.getStringExtra("USER_NAME")

        // 2. Display the data
        if (username != null) {
            binding.tvWelcome.text = "Welcome, $username"
        } else {
            binding.tvWelcome.text = "Welcome, Guest"
        }
    }
}