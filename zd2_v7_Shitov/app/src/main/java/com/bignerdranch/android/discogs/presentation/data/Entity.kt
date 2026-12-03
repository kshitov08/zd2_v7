package com.bignerdranch.android.discogs.presentation.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
data class Entity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val artist: String,
    val title: String,
    val year: String
)