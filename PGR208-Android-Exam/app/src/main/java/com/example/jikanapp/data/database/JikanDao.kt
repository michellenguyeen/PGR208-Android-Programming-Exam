package com.example.jikanapp.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update


@Dao
interface JikanDao {
    @Query("SELECT * FROM JikanEntity")
    suspend fun getAllJikans(): List<JikanEntity>

    @Query("SELECT * FROM JikanEntity WHERE id = :id")
    suspend fun getJikanById(id: Int): JikanEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJikan(newJikan: JikanEntity): Long

    @Delete
    suspend fun deleteJikan(selectedJikan: JikanEntity): Int

    @Update
    suspend fun updateJikan(selectedJikan: JikanEntity): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(newFavorite: FavoriteJikanEntity)

    @Query("SELECT * FROM FavoriteJikanEntity")
    suspend fun getAllFavoriteJikans(): List<FavoriteJikanEntity>

    @Delete
    suspend fun removeFromFavorites(selectedJikan: FavoriteJikanEntity): Int

    @Query("SELECT * FROM FavoriteJikanEntity ORDER BY title ASC")
    suspend fun sortFavoritesAsc(): List<FavoriteJikanEntity>

    @Query("SELECT * FROM FavoriteJikanEntity ORDER BY year DESC")
    suspend fun sortFavoritesByYearDesc(): List<FavoriteJikanEntity>

}