package com.example.gowakapp.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.gowakapp.R

sealed class BottomNavItem(
    val screen: AppScreens,
    val icon: ImageVector,
    val labelStringRes: Int
) {
    object Home :
        BottomNavItem(AppScreens.Home, Icons.Default.Home, R.string.home)

    object Favorite :
        BottomNavItem(AppScreens.Favorites, Icons.Default.Favorite, R.string.favorites)

    object Alerts :
        BottomNavItem(AppScreens.Alerts, Icons.Default.Notifications, R.string.alerts)

    object Settings :
        BottomNavItem(AppScreens.Settings, Icons.Default.Settings, R.string.settings)

}