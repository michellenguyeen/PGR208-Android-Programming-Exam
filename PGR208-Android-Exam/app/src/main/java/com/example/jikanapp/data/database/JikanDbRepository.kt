package com.example.jikanapp.data.database

import android.content.Context
import android.util.Log
import androidx.room.Room
import com.example.jikanapp.data.api.Jikan

object JikanDbRepository {
    private lateinit var _appDatabase: AppDatabase
    private val _jikanDao by lazy { _appDatabase.jikanDao() }

    fun initializeDatabase(context: Context) {
        _appDatabase = Room.databaseBuilder(
            context = context,
            klass = AppDatabase::class.java,
            name = "animer"
        ).build()
    }

    suspend fun getAllJikans(): List<JikanEntity> {
        try {
            return _jikanDao.getAllJikans()
        } catch (e: Exception) {
            Log.d("getAllJikansCatch", e.toString())
            return emptyList()
        }
    }

    suspend fun getJikanById(id: Int): JikanEntity? {
        try {
            return _jikanDao.getJikanById(id)
        } catch (e: Exception) {
            Log.d("getJikanByIdCatch", e.toString())
            return null
        }
    }

    suspend fun insertJikan(newJikan: JikanEntity): Long {
        try {
            return _jikanDao.insertJikan(newJikan)
        } catch (e: Exception) {
            Log.d("insertJikansCatch", e.toString())
            return -1L
        }
    }

    suspend fun deleteJikan(selectedJikan: JikanEntity): Int {
        try {
            return _jikanDao.deleteJikan(selectedJikan)
        } catch (e: Exception) {
            Log.d("deleteJikanCatch", e.toString())
            return -1
        }
    }

    suspend fun updateJikan(selectedJikan: JikanEntity): Int {
        try {
            return _jikanDao.updateJikan(selectedJikan)
        } catch (e: Exception) {
            Log.d("updateJikanCatch", e.toString())
            return -1
        }
    }

    suspend fun addFavorite(jikan: Jikan) {
        val favoriteJikan = FavoriteJikanEntity(
            id = jikan.malId,
            title = jikan.title,
            image = jikan.images.jpg.image_url,
            year = jikan.year
        )
        _jikanDao.insertFavorite(favoriteJikan)
    }

    suspend fun getAllFavoriteJikans(): List<FavoriteJikanEntity> {
        try {
            return _jikanDao.getAllFavoriteJikans()
        } catch (e: Exception) {
            Log.d("getAllFavoriteJikansCatch", e.toString())
            return emptyList()
        }
    }

    suspend fun removeFromFavorites(selectedJikan: FavoriteJikanEntity): Int {
        try {
            return _jikanDao.removeFromFavorites(selectedJikan)
        } catch (e: Exception) {
            Log.d("removeFromFavoritesCatch", e.toString())
            return -1
        }
    }

    suspend fun sortFavoritesAsc(): List<FavoriteJikanEntity> {
        try {
            return _jikanDao.sortFavoritesAsc()
        } catch (e: Exception) {
            Log.d("sortFavoritesAscCaught", e.toString())
            return emptyList()
        }
    }

    suspend fun sortFavoritesByYearDesc(): List<FavoriteJikanEntity> {
        try {
            return _jikanDao.sortFavoritesByYearDesc()
        } catch (e: Exception) {
            Log.d("sortFavoritesByYearAsc", e.toString())
            return emptyList()
        }
    }
}