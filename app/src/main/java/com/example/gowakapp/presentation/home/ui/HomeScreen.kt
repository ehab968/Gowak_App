package com.example.gowakapp.presentation.home.ui

import android.Manifest
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.core.utils.LocationHelper
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse
import com.example.gowakapp.presentation.home.ui.components.HomeScreenBody
import com.example.gowakapp.presentation.home.view_model.HomeUiState
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel,
    hourlyState: HomeUiState<HourlyForecastResponse>,
    dailState: HomeUiState<DailyForecastResponse>,
    onReloadClick: () -> Unit
) {
    val context = LocalContext.current
    val locationHelper = LocationHelper(context)
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)

    
    LaunchedEffect(permissionState.status) {
        if (!permissionState.status.isGranted) {
            permissionState.launchPermissionRequest()
        } else {
            if (!locationHelper.isGpsEnabled(context)) {
                Toast.makeText(context, "Please enable GPS", Toast.LENGTH_SHORT).show()
                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                context.startActivity(intent)
            } else {
                locationHelper.getCurrentLocation(onLocationReceived = { lat, lon ->
                    viewModel.loadWeather(lat, lon)
                }, onError = { error ->
                    Toast.makeText(context, "Error getting location: $error", Toast.LENGTH_SHORT)
                        .show()
                })
            }
        }
    }


    when (hourlyState) {
        is HomeUiState.Success -> HomeScreenBody(hourlyState.data, onReloadClick)

        is HomeUiState.Error -> {
            Toast.makeText(context, "Error: ${hourlyState.message}", Toast.LENGTH_SHORT).show()
        }

        else -> LoadingState()
    }
}