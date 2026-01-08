package com.example.helloandroid

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.DialogFragment

class ProfileInfo : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile_info, container, false)

        val tvTitle = view.findViewById<TextView>(R.id.tvDetailTitle)
        val tvDescription = view.findViewById<TextView>(R.id.tvDetailDescription)
        val btnClose = view.findViewById<Button>(R.id.btnClose)

        // Set the text from the arguments
        tvTitle.text = arguments?.getString("arg_title")
        tvDescription.text = arguments?.getString("arg_description")

        view.findViewById<Button>(R.id.btnClose).setOnClickListener { dismiss() }
        return view

//        Get the data passed from MainActivity
//        title.text = arguments?.getString("display_text")

        btnClose.setOnClickListener {
            dismiss() // This closes the white box
        }

        return view
    }

    private fun findViewById(tvDetailTitle: Any) {}

    companion object {
        fun newInstance(title: String, description: String): ProfileInfo {
            val fragment = ProfileInfo()
            val args = Bundle()
            args.putString("arg_title", title)
            args.putString("arg_description", description)
            fragment.arguments = args
            return fragment
        }
    }
}