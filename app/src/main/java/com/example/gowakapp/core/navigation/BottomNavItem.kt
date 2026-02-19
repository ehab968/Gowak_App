package com.example.gowakapp.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val screen: AppScreens,
    val icon: ImageVector,
    val label: String
) {
    object Home : BottomNavItem(AppScreens.Home, Icons.Default.Home, "Home")
    object Favorite : BottomNavItem(AppScreens.Favorites, Icons.Default.Favorite, "favorite")
    object Alerts :
        BottomNavItem(AppScreens.Alerts, Icons.Default.Notifications, "Alerts")

    object Settings : BottomNavItem(AppScreens.Settings, Icons.Default.Settings, "Settings")

}