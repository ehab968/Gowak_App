package com.example.gowakapp.core.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.example.gowakapp.presentation.home.view_model.HomeViewModelFactory
import com.example.gowakapp.presentation.splash.ui.SplashScreen


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier) {

    val navController = navController

    NavHost(
        navController = navController,
        startDestination = AppScreens.Home,
        modifier = modifier
    ) {

        composable<AppScreens.Splash> {
            SplashScreen(navController)
        }

        composable<AppScreens.Home> {
            val factory = HomeViewModelFactory()
            val viewModel = viewModel<HomeViewModel>(factory = factory)
            val hourlyState = viewModel.hourlyState.collectAsState()
            val dailyState = viewModel.dailyState.collectAsState()

            HomeScreen(
                navController = navController,
                viewModel = viewModel,
                hourlyState = hourlyState.value,
                dailyState = dailyState.value,
                onReloadClick = {
                    viewModel.reloadWeather()
                })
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
