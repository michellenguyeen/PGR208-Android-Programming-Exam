package com.example.jikanapp.data.api

import com.google.gson.annotations.SerializedName

data class Jikan(
    @SerializedName("mal_id")
    val malId: Int,
    val title: String,
    val images: JikanImage,
    val year: Int
)

data class JikanImage(
    val jpg: CoverArt
)

data class CoverArt(
    val image_url: String
)