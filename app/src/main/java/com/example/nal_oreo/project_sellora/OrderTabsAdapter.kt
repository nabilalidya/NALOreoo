package com.example.nal_oreo.project_sellora

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class OrderTabsAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> OrderStatusFragment.newInstance("Dikemas")
            1 -> OrderStatusFragment.newInstance("Dikirim")
            else -> OrderStatusFragment.newInstance("Selesai")
        }
    }
}