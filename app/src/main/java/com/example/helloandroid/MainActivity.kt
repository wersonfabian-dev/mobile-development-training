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
        val arrowTerms = findViewById<ImageView>(R.id.imgArrow2b)


    // 2. Set click listeners
        arrowPersonalInfo.setOnClickListener {
            openDetailFragment("Personal Information", "Here you can manage your name, email, and profile picture settings.")
        }

        arrowTimeSpent.setOnClickListener {
            openDetailFragment("Time Spent Analytics", "You have spent 4 hours on the app this week. Keep up the good work!")
        }

        arrowPolicy.setOnClickListener {
            openDetailFragment("Privacy & Policy", "sample2")
        }
        arrowTerms.setOnClickListener {
            openDetailFragment("Terms & Conditions", "sample 3")
        }

    }
    private fun openDetailFragment(textToDisplay: String , description: String) {
        val detailFragment = ProfileInfo.newInstance(textToDisplay , description)

        // Use .show() instead of .replace()
        // This automatically dims the background and centers the white box
        detailFragment.show(supportFragmentManager, "ProfileInfoDialog")
    }


}