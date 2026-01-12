package com.example.categorytabsapp

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class CategoryPagerAdapter(activity: FragmentActivity)
    : FragmentStateAdapter(activity) {


    private val categories = listOf(
        "Entertainment",
        "Lifestyle",
        "Technology"
    )


    override fun getItemCount(): Int = categories.size


    override fun createFragment(position: Int): Fragment {
        return CategoryFragment.newInstance(categories[position])
    }


    fun getCategoryTitle(position: Int): String = categories[position]
}