package com.bignerdranch.android.discogs.presentation

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bignerdranch.android.discogs.R
import com.bignerdranch.android.discogs.presentation.data.AppDatabase


class ListFragment : Fragment (R.layout.fragment_list) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_albums)
        val tvEmpty = view.findViewById<TextView>(R.id.tv_empty_list)
        val db = AppDatabase.getDatabase(requireContext())

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lateinit var adapter: AlbumAdapter

        fun refreshList() {
            val list = db.albumDao().getAllAlbums()
            adapter.updateData(list)
            tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }

        adapter = AlbumAdapter(mutableListOf()) { albumToDelete ->
            db.albumDao().deleteAlbum(albumToDelete)
            Toast.makeText(requireContext(), "Удалено", Toast.LENGTH_SHORT).show()
            refreshList()
        }

        recyclerView.adapter = adapter
        refreshList()
    }
}