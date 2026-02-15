package com.example.gowakapp.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.presentation.splash.ui.SplashScreen


@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier) {

    val navController = navController

    NavHost(
        navController = navController,
        startDestination = AppScreens.Splash,
        modifier = modifier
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
