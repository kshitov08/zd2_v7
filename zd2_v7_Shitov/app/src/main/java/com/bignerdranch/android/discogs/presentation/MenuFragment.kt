package com.bignerdranch.android.discogs.presentation

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.bignerdranch.android.discogs.R

class MenuFragment : Fragment(R.layout.fragment_menu) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnList = view.findViewById<LinearLayout>(R.id.btn_list)
        val btnAdd = view.findViewById<LinearLayout>(R.id.btn_add)

        btnList.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(ListFragment(), addToBackStack = true)
        }

        btnAdd.setOnClickListener {
            (activity as? MainActivity)?.replaceFragment(AddFragment(), addToBackStack = true)
        }
    }
}