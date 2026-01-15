package com.example.registerandloginapp

import com.example.registerandloginapp.databinding.ActivityRegisterBinding
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        binding.btnRegister.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val password = binding.etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Perform DB operations on a background thread
            lifecycleScope.launch(Dispatchers.IO) {
                val existingUser = db.userDao().getUserByUsername(username)

                if (existingUser != null) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@RegisterActivity, "User already exists!", Toast.LENGTH_LONG).show()
                    }
                } else {
                    val encrypted = CryptoHelper.encrypt(password)
                    db.userDao().registerUser(User(username, encrypted))

                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@RegisterActivity, "Success!", Toast.LENGTH_SHORT).show()
                        finish() // Go back to Login
                    }
                }
            }
        }
    }
}