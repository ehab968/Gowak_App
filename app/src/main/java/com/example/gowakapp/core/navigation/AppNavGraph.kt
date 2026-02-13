package com.example.gowakapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gowakapp.features.home.ui.HomeScreen
import com.example.gowakapp.features.splash.ui.SplashScreen


@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreens.Splash
    ) {

        composable<AppScreens.Splash> {
            SplashScreen(navController)
        }

        composable<AppScreens.Home> {
            HomeScreen(navController)
        }

        composable<AppScreens.Favorites> {
//            FavoritesScreen()
        }

        composable<AppScreens.Settings> {
//            SettingsScreen()
        }

        composable<AppScreens.Alerts> {
//            AlertsScreen()
        }
    }
}
