package com.example.gowakapp.core.navigation

import kotlinx.serialization.Serializable

sealed class AppScreens() {

    @Serializable
    object Splash : AppScreens()

    @Serializable
    object MainGraph : AppScreens()

    @Serializable
    object Home : AppScreens()

    @Serializable
    object Favorites : AppScreens()

    @Serializable
    object Settings : AppScreens()

    @Serializable
    object Alerts : AppScreens()

    @Serializable
    object Map : AppScreens()
}
