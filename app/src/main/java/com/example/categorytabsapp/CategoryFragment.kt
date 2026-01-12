package com.example.categorytabsapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class CategoryFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_category, container, false)
        val textView = view.findViewById<TextView>(R.id.categoryTitle)


        val category = arguments?.getString(ARG_CATEGORY)
        textView.text = category


        return view
    }


    companion object {
        private const val ARG_CATEGORY = "category"


        fun newInstance(category: String): Fragment {
            val fragment = CategoryFragment()
            val bundle = Bundle()
            bundle.putString(ARG_CATEGORY, category)
            fragment.arguments = bundle
            return fragment
        }
    }
}