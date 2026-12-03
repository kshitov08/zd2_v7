package com.bignerdranch.android.discogs.presentation

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bignerdranch.android.discogs.R
import org.json.JSONObject

class LoginFragment : Fragment(R.layout.fragment_login) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val login1 = view.findViewById<EditText>(R.id.et_login)
        val password1 = view.findViewById<EditText>(R.id.et_password)
        val btnsign = view.findViewById<Button>(R.id.btn_login)

        val sharedPref = requireActivity().getSharedPreferences("discogs_prefs", Context.MODE_PRIVATE)

        val savedJsonString = sharedPref.getString("user_data_json", null)
        if (!savedJsonString.isNullOrEmpty()){
            try{
                val jsonObject = JSONObject(savedJsonString)
                login1.setText(jsonObject.optString("login", ""))
            } catch (e: Exception){
                e.printStackTrace()
            }
        }

        btnsign.setOnClickListener {
            val login2 = login1.text.toString()
            val password2 = password1.text.toString()

            if (login2 != "" && password2 != "")
            {
                val userJson = JSONObject().apply {
                    put("login", login2)
                    put("password", password2)
                }
                sharedPref.edit()
                    .putString("user_data_json", userJson.toString())
                    .apply()

                (activity as? MainActivity)?.replaceFragment(MenuFragment(), addToBackStack = false)
            }
            else {
                Toast.makeText(requireContext(), "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show()
            }
        }
    }
}