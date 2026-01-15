package com.example.registerandloginapp

import android.content.Intent
import android.widget.Toast
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.registerandloginapp.databinding.ActivityLoginBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        // Go to Register Screen
        binding.tvSignUp.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Inside LoginActivity.kt
        binding.btnLogin.setOnClickListener {
            val user = binding.etUser.text.toString()
            val inputPass = binding.etPass.text.toString()

            lifecycleScope.launch(Dispatchers.IO) {
                val dbUser = db.userDao().getUserByUsername(user)

                if (dbUser != null) {
                    val decryptedPass = CryptoHelper.decrypt(dbUser.password)

                    if (decryptedPass == inputPass) {
                        val intent = Intent(this@LoginActivity, WelcomeActivity::class.java)
                        intent.putExtra("USER_NAME", user)
                        startActivity(intent)
                    } else {
                        showError("Wrong Password")
                    }
                } else {
                    showError("User not found")
                }
            }
        }
    }

    private suspend fun showError(msg: String) {
        withContext(Dispatchers.Main) {
            Toast.makeText(this@LoginActivity, msg, Toast.LENGTH_SHORT).show()
        }
    }
}