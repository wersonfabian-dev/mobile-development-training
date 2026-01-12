package com.example.helloandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_settings, container, false)

        // Find the button inside the inflated view
        val btnLogout = view.findViewById<Button>(R.id.btnSettingsLogout)

        btnLogout.setOnClickListener {
            // Use requireContext() because fragments don't have their own Context
            Toast.makeText(
                requireContext(),
                "Successfully Logged out!",
                Toast.LENGTH_SHORT
            ).show()

            // In a real app, you would navigate back to a Login Screen here
        }

        return view
    }
}