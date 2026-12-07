package com.example.jikanapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoutes {

    @Serializable
    object JikanSearchRoute : NavRoutes()

    @Serializable
    object JikanShowAllRoute : NavRoutes()

    @Serializable
    object CreateJikanRoute : NavRoutes()

    @Serializable
    data class CreateJikanDetailsRoute(
        val animeId: Int
    ) : NavRoutes()

    @Serializable
    object JikanFavoriteRoute : NavRoutes()

}