package com.example.helloandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // 1. Setup "Become a Publisher" click
        val becomePublisher = view.findViewById<TextView>(R.id.becomePublisher)
        becomePublisher.setOnClickListener {
            Toast.makeText(requireContext(), "You are now a Publisher!", Toast.LENGTH_SHORT).show()
        }

        // 2. Prepare Data for RecyclerView
        val profileItems = listOf(
            ProfileItem("Personal Information", "Manage your account details."),
            ProfileItem("Time Spent", "View your usage analytics."),
            ProfileItem("Privacy Policy", "Read our terms and conditions."),
            ProfileItem("Terms & Conditions", "Legal agreements.")
        )

        // 3. Setup RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvProfileItems)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Pass the click logic to the Adapter
        recyclerView.adapter = ProfileAdapter(profileItems) { item ->
            showWhiteBox(item.title, item.description)
        }

        return view
    }

    // This launches the white box dialog you created earlier
    private fun showWhiteBox(title: String, desc: String) {
        val detailFragment = ProfileInfo.newInstance(title, desc)
        detailFragment.show(childFragmentManager, "ProfileInfoDialog")
    }
}