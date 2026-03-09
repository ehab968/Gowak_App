package com.example.gowakapp.core.navigation

import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import com.example.gowakapp.presentation.alert.ui.AlertScreen
import com.example.gowakapp.presentation.alert.viewmodel.AlertViewModel
import com.example.gowakapp.presentation.favorite.ui.FavoriteScreen
import com.example.gowakapp.presentation.favorite.viewmodel.FavoriteViewModel
import com.example.gowakapp.presentation.home.ui.HomeScreen
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.example.gowakapp.presentation.map.MapScreen
import com.example.gowakapp.presentation.setting.ui.SettingsScreen
import com.example.gowakapp.presentation.setting.viewmodel.SettingsViewModel
import com.example.gowakapp.presentation.splash.ui.SplashScreen
import org.koin.androidx.compose.koinViewModel


@SuppressLint("NewApi")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier,
    snackBarHostState: SnackbarHostState
) {

    NavHost(
        navController = navController,
        startDestination = AppScreens.Splash,
        modifier = modifier
    ) {

        composable<AppScreens.Splash> {
            SplashScreen(navController)
        }

        navigation<AppScreens.MainGraph>(
            startDestination = AppScreens.Home
        ) {
            composable<AppScreens.Home> {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppScreens.MainGraph)
                }
                val viewModel: HomeViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
                val hourlyState = viewModel.hourlyState.collectAsStateWithLifecycle()
                val dailyState = viewModel.dailyState.collectAsStateWithLifecycle()
                val isFavorite = viewModel.isFavorite.collectAsStateWithLifecycle()
                val windUnit = viewModel.windUnitState.collectAsStateWithLifecycle()
                val tempUnit = viewModel.temperatureUnitState.collectAsStateWithLifecycle()
                HomeScreen(
                    navController = navController,
                    snackBarHostState = snackBarHostState,
                    viewModel = viewModel,
                    hourlyState = hourlyState.value,
                    dailyState = dailyState.value,
                    onReloadClick = { viewModel.reloadWeather() },
                    isFav = isFavorite.value,
                    onFavoriteClick = { viewModel.toggleFavorite() },
                    windUnit = windUnit.value,
                    tempUnits = tempUnit.value
                )
            }

            composable<AppScreens.Map> {
                val navBackStackEntry by navController.currentBackStackEntryAsState()

                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppScreens.MainGraph)
                }

                val viewModel: HomeViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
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
                val favoriteViewModel: FavoriteViewModel = koinViewModel()
                val uiState = favoriteViewModel.favoriteState.collectAsStateWithLifecycle()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppScreens.MainGraph)
                }

                val homeViewModel: HomeViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
                FavoriteScreen(
                    navController = navController,
                    favoriteViewModel = favoriteViewModel,
                    uiState = uiState.value,
                    homeViewModel = homeViewModel,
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

                val viewModel: SettingsViewModel = koinViewModel()
                val tempUnits by viewModel.tempUnitsState.collectAsState()
                val language by viewModel.languageState.collectAsState()
                val windUnit by viewModel.windState.collectAsState()
                SettingsScreen(
                    viewModel = viewModel,
                    tempUnits = tempUnits,
                    language = language,
                    windUnit = windUnit
                )
            }

            composable<AppScreens.Alerts> {
                val alertViewModel: AlertViewModel = koinViewModel()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val parentEntry = remember(navBackStackEntry) {
                    navController.getBackStackEntry(AppScreens.MainGraph)
                }

                val homeViewModel: HomeViewModel = koinViewModel(viewModelStoreOwner = parentEntry)

                AlertScreen(alertViewModel, homeViewModel, snackBarHostState)
            }
        }
    }
}
