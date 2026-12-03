package com.bignerdranch.android.discogs.presentation.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AlbumDao {
    @Query("SELECT * FROM albums ORDER BY id DESC")
    fun getAllAlbums(): List<Entity>

    @Insert
    fun insertAlbum(album: Entity)

    @Delete
    fun deleteAlbum(album: Entity)
}