package com.example.jikanapp.data.api

import android.util.Log
import androidx.compose.ui.platform.LocalGraphicsContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object JikanRepository {

    private val _okHttpClient = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().setLevel(
                HttpLoggingInterceptor.Level.BODY
            )
        ).build()

    private val _retrofit = Retrofit.Builder()
        .client(_okHttpClient)
        .baseUrl("https://api.jikan.moe/v4/") // La til "/" på slutten
        .addConverterFactory(
            GsonConverterFactory.create()
        ).build()

    private val _jikanService = _retrofit.create(JikanService::class.java)

    suspend fun getJikanById(id: Int): Jikan? { // denne funksjonen tar imot id og skal få Pokemon objekt eller null
        try {
            val response = _jikanService.getJikanById(id)
            Log.d("catch getById", response.toString()) // log av debugging

            if (response.isSuccessful) {
                val jikanData = response.body()?.data
                return jikanData
            } else {
                return null
            }

        } catch (e: Exception) {
            Log.d("getJikanByIdCatch", e.toString())
            return null
        }
    }

    suspend fun getAllJikan(): List<Jikan> {
        try {
            val response = _jikanService.getAllCharacters()

            if (response.isSuccessful) {
                return response.body()?.data ?: emptyList()
            } else {
                return emptyList()
            }
        } catch (e: Exception) {
            Log.d("getAllJikanCatch", e.toString())
            return emptyList()
        }
    }

    suspend fun getJikansByTitle(title: String): List<Jikan> {
        val response = _jikanService.getJikansByTitle(title)

        if (response.isSuccessful) {
            return response.body()?.data ?: emptyList()
        } else {
            return emptyList()
        }
    }
}