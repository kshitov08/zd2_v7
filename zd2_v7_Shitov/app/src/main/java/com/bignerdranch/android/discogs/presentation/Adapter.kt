package com.bignerdranch.android.discogs.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bignerdranch.android.discogs.R
import com.bignerdranch.android.discogs.presentation.data.Entity
class AlbumAdapter(
    private var albums: MutableList<Entity>,
    private val onDeleteClick: (Entity) -> Unit
) : RecyclerView.Adapter<AlbumAdapter.AlbumViewHolder>() {

    class AlbumViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvArtist: TextView = view.findViewById(R.id.tv_item_artist)
        val tvAlbum: TextView = view.findViewById(R.id.tv_item_album)
        val btnDelete: ImageView = view.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlbumViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item, parent, false)
        return AlbumViewHolder(view)
    }

    override fun onBindViewHolder(holder: AlbumViewHolder, position: Int) {
        val item = albums[position]
        holder.tvArtist.text = item.artist
        holder.tvAlbum.text = "${item.title} (${item.year})"

        holder.btnDelete.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount(): Int = albums.size

    fun updateData(newAlbums: List<Entity>) {
        albums.clear()
        albums.addAll(newAlbums)
        notifyDataSetChanged()
    }
}