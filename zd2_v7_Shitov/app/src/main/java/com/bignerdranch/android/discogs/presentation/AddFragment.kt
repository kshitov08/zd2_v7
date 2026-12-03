package com.bignerdranch.android.discogs.presentation

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.bignerdranch.android.discogs.R
import com.bignerdranch.android.discogs.presentation.data.Entity
import com.bignerdranch.android.discogs.presentation.data.AppDatabase
import org.json.JSONObject
import java.net.URLEncoder

class AddFragment : Fragment(R.layout.fragment_add) {

    private val discogsToken = "WpIjIMReysCDjPhSUdpdCeZWXyTkjCiCmSYWiShy"

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val edit = view.findViewById<EditText>(R.id.et_search)
        val btnSearch = view.findViewById<Button>(R.id.btn_search)
        val btnSave = view.findViewById<Button>(R.id.btn_save)
        val tv = view.findViewById<TextView>(R.id.tv_result)

        val db = AppDatabase.getDatabase(requireContext())

        var curArtist = ""
        var curAlbum = ""
        var curYear = ""
        var found = false

        btnSearch.setOnClickListener {
            val q = edit.text.toString().trim()
            if (q.isEmpty()) {
                Toast.makeText(requireContext(), "Введите исполнителя или альбом", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            tv.text = "Поиск..."
            found = false

            val encodedQuery = URLEncoder.encode(q, "UTF-8")
            val baseUrl = "https://api." + "discogs.com/database/search"
            val url = "$baseUrl?q=$encodedQuery&type=release"

            val request = object : StringRequest(
                Request.Method.GET, url,
                { response ->
                    Log.d("MyLog", "Response: $response")
                    try {
                        val jsonObject = JSONObject(response)
                        val results = jsonObject.getJSONArray("results")

                        if (results.length() > 0) {
                            val firstItem = results.getJSONObject(0)
                            val fullTitle = firstItem.optString("title", "Неизвестно")
                            curYear = firstItem.optString("year", "—")

                            val parts = fullTitle.split(" - ", limit = 2)
                            curArtist = if (parts.size == 2) parts[0] else fullTitle
                            curAlbum = if (parts.size == 2) parts[1] else "Альбом"
                            found = true

                            tv.text = buildString {
                                append("Исполнитель: $curArtist\n")
                                append("Альбом: $curAlbum\n")
                                append("Год: $curYear")
                            }
                        } else {
                            tv.text = "Ничего не найдено"
                        }
                    } catch (e: Exception) {
                        tv.text = "Ошибка парсинга"
                        Log.e("MyLog", "err", e)
                    }
                },
                { error ->
                    val statusCode = error.networkResponse?.statusCode
                    tv.text = if (statusCode != null) "Ошибка API: код $statusCode" else "Не найдено / нет сети"
                    Log.d("MyLog", "Volley error: ${error.message}")
                }
            ) {
                override fun getHeaders(): MutableMap<String, String> {
                    val headers = HashMap<String, String>()
                    headers["User-Agent"] = "ShitovWearOSStudentProject/1.0"
                    headers["Authorization"] = "Discogs token=$discogsToken"
                    return headers
                }
            }

            Volley.newRequestQueue(requireContext()).add(request)
        }

        btnSave.setOnClickListener {
            if (!found) {
                Toast.makeText(requireContext(), "Сначала найдите альбом", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            db.albumDao().insertAlbum(
                Entity(
                    artist = curArtist,
                    title = curAlbum,
                    year = curYear
                )
            )
            Toast.makeText(requireContext(), "Сохранено", Toast.LENGTH_SHORT).show()
            (activity as? MainActivity)?.replaceFragment(ListFragment(), addToBackStack = true)
        }
    }
}