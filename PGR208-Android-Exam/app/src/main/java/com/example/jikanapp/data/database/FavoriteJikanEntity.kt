package com.example.jikanapp.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FavoriteJikanEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val title: String,
    val image: String,
    val year: Int
)
