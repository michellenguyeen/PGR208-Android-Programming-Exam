package com.example.jikanapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [JikanEntity::class, FavoriteJikanEntity::class],
    version = 1,
    exportSchema = true
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun jikanDao(): JikanDao
}