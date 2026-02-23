package com.example.gowakapp.core.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.gowakapp.presentation.favorite.ui.FavoriteScreen
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModel
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModelFactory
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.example.gowakapp.presentation.home.view_model.HomeViewModelFactory
import com.example.gowakapp.presentation.map.MapScreen
import com.example.gowakapp.presentation.setting.ui.SettingsScreen
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModel
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModelFactory
import com.example.gowakapp.presentation.splash.ui.SplashScreen


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier,
    snackBarHostState: SnackbarHostState
) {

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
            val context = LocalContext.current.applicationContext
            val factory = HomeViewModelFactory(context)
            val viewModel = viewModel<HomeViewModel>(factory = factory)
            val hourlyState = viewModel.hourlyState.collectAsStateWithLifecycle()
            val dailyState = viewModel.dailyState.collectAsStateWithLifecycle()
            val isFavorite = viewModel.isFavorite.collectAsStateWithLifecycle()
            HomeScreen(
                navController = navController,
                snackBarHostState = snackBarHostState,
                viewModel = viewModel,
                hourlyState = hourlyState.value,
                dailyState = dailyState.value,
                onReloadClick = { viewModel.reloadWeather() },
                isFav = isFavorite.value,
                onFavoriteClick = { viewModel.toggleFavorite() }
            )
        }

        composable<AppScreens.Map> {
            val navBackStackEntry by navController.currentBackStackEntryAsState()

            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry(AppScreens.Home)
            }

            val viewModel: HomeViewModel =
                viewModel(parentEntry)
            MapScreen(
                onLocationSelected = { lat, lon ->
                    viewModel.loadWeather(lat, lon)
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AppScreens.Favorites> {
            val context = LocalContext.current.applicationContext
            val factory = FavoriteViewModelFactory(context)
            val viewModel = viewModel<FavoriteViewModel>(factory = factory)
            val state = viewModel.favoriteState.collectAsStateWithLifecycle()

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val parentEntry = remember(navBackStackEntry) {
                navController.getBackStackEntry(AppScreens.Home)
            }
            val homeViewModel = viewModel<HomeViewModel>(parentEntry)
            FavoriteScreen(
                navController = navController,
                viewModel = viewModel,
                state = state.value,
                snackBarHostState = snackBarHostState,
                onFavoriteClick = { lat, lon ->
                    homeViewModel.loadWeather(lat, lon)
                    navController.popBackStack(
                        route = AppScreens.Home,
                        inclusive = false
                    )
                }
            )
        }

        composable<AppScreens.Settings> {
            val context = LocalContext.current.applicationContext
            val factory = SettingsViewModelFactory(context)
            val viewModel = viewModel<SettingsViewModel>(factory = factory)
            val units by viewModel.units.collectAsStateWithLifecycle()
            val language by viewModel.language.collectAsStateWithLifecycle()
            SettingsScreen(
                viewModel = viewModel,
                units = units,
                language = language
            )
        }

        composable<AppScreens.Alerts> {
//            AlertsScreen()
        }
    }
}
