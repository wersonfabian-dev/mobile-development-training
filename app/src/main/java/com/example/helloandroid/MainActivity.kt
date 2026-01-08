package com.example.helloandroid

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClickMe = findViewById<Button>(R.id.btnClickMe)

        btnClickMe.setOnClickListener {
            Toast.makeText(
                this,
                "Successfully Logged out!",
                Toast.LENGTH_SHORT
            ).show()
        }

        val becomePublisher = findViewById<TextView>(R.id.becomePublisher)

        becomePublisher.setOnClickListener {
            Toast.makeText(
                this,
                "You are now a Publisher!",
                Toast.LENGTH_SHORT
            ).show()
        }

    // 1. Find the arrows by their IDs from your XML
        val arrowPersonalInfo = findViewById<ImageView>(R.id.imgArrow1)
        val arrowTimeSpent = findViewById<ImageView>(R.id.imgArrow2)
        val arrowPolicy = findViewById<ImageView>(R.id.imgArrow1b)

    // 2. Set click listeners
        arrowPersonalInfo.setOnClickListener {
            openDetailFragment("Personal Information Screen")
        }

        arrowTimeSpent.setOnClickListener {
            openDetailFragment("Time Spent Analytics")
        }

        arrowPolicy.setOnClickListener {
            openDetailFragment("Privacy Policy & Terms")
        }
    }
    private fun openDetailFragment(textToDisplay: String) {
        val detailFragment = ProfileInfo.newInstance(textToDisplay)

        // Use .show() instead of .replace()
        // This automatically dims the background and centers the white box
        detailFragment.show(supportFragmentManager, "ProfileInfoDialog")
    }


}