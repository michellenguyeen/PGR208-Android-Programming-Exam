package com.example.jikanapp.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface JikanService {

    @GET("anime/{id}")
    suspend fun getJikanById(
        @Path("id") id: Int
    ): Response<JikanSingleResponse>

    @GET("anime")
    suspend fun getAllCharacters(): Response<JikanListResponse>

    @GET("anime")
    suspend fun getJikansByTitle(
        @Query("q") query: String
    ): Response<JikanListResponse>
}