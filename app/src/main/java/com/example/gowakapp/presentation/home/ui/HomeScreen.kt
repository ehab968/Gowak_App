package com.example.gowakapp.presentation.home.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import com.example.gowakapp.R
import com.example.gowakapp.core.components.ErrorDialog
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.core.components.NoInternetScreen
import com.example.gowakapp.core.navigation.AppScreens
import com.example.gowakapp.core.utils.LocationHelper
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse
import com.example.gowakapp.presentation.home.ui.components.HomeScreenBody
import com.example.gowakapp.presentation.home.view_model.HomeUiState
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionState
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel,
    hourlyState: HomeUiState<HourlyForecastResponse>,
    dailyState: HomeUiState<DailyForecastResponse>,
    isFav: Boolean,
    onReloadClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    snackBarHostState: SnackbarHostState,
    windUnit: String,
    tempUnits: String

) {
    val context = LocalContext.current
    val locationHelper = LocationHelper(context)
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)


    LaunchedEffectAction(permissionState, locationHelper, context, viewModel)

    when {
        hourlyState is HomeUiState.NoInternet || dailyState is HomeUiState.NoInternet -> {
            NoInternetScreen(onRetry = { viewModel.reloadWeather() })
        }

        hourlyState is HomeUiState.Success && dailyState is HomeUiState.Success -> {
            HomeScreenBody(
                hourlyState.data,
                dailyState.data,
                onReloadClick,
                onFavoriteClick = onFavoriteClick,
                onMapClick = { navController.navigate(AppScreens.Map) },
                isFav = isFav,
                windUnit = windUnit,
                tempUnits = tempUnits
            )
        }


        hourlyState is HomeUiState.Error -> {
            ErrorDialog(
                message = hourlyState.message,
                onRetry = { viewModel.reloadWeather() },
                confirmButtonText = stringResource(R.string.retry),
                dismissButtonText = stringResource(R.string.cancel),
            )
        }

        dailyState is HomeUiState.Error -> {
            ErrorDialog(
                message = dailyState.message,
                onRetry = { viewModel.reloadWeather() },
                confirmButtonText = stringResource(R.string.retry),
                dismissButtonText = stringResource(R.string.cancel),
            )
        }

        else -> LoadingState()
    }

    LaunchedEffect(viewModel.favoriteEvent) {
        viewModel.favoriteEvent.collect { messageRes ->
            snackBarHostState.showSnackbar(
                message = context.resources.getString(messageRes),
                actionLabel = context.resources.getString(R.string.ok),
                duration = SnackbarDuration.Short
            )
        }
    }
}

@Composable
@OptIn(ExperimentalPermissionsApi::class)
private fun LaunchedEffectAction(
    permissionState: PermissionState,
    locationHelper: LocationHelper,
    context: Context,
    viewModel: HomeViewModel
) {
    LaunchedEffect(permissionState.status) {
        if (!permissionState.status.isGranted) {
            permissionState.launchPermissionRequest()
        } else {
            if (!locationHelper.isGpsEnabled(context)) {
                Toast.makeText(
                    context,
                    context.getString(R.string.please_enable_gps), Toast.LENGTH_SHORT
                ).show()
                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                context.startActivity(intent)
            } else {
                locationHelper.getCurrentLocation(onLocationReceived = { lat, lon ->
                    viewModel.loadInitialWeather(lat, lon)
                }, onError = { error ->
                    Toast.makeText(context, "Error getting location: $error", Toast.LENGTH_SHORT)
                        .show()
                })
            }
        }
    }
}