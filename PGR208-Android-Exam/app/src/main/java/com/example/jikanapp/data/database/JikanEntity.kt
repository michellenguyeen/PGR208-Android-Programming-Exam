package com.example.jikanapp.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class JikanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val genre: String,
    val type: String,
)
