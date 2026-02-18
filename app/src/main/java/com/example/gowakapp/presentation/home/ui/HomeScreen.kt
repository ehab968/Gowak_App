package com.example.gowakapp.presentation.home.ui

import android.Manifest
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.core.components.LoadingState
import com.example.gowakapp.core.utils.LocationHelper
import com.example.gowakapp.presentation.home.ui.components.HomeScreenBody
import com.example.gowakapp.presentation.home.view_model.HomeUiState
import com.example.gowakapp.presentation.home.view_model.HomeViewModel
import com.example.gowakapp.ui.theme.GowakAppTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel,
    state: HomeUiState,
    onReloadClick: () -> Unit
) {
    val context = LocalContext.current
    val location = LocationHelper(context)
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)
    LaunchedEffect(permissionState.status) {
        if (!permissionState.status.isGranted) {
            permissionState.launchPermissionRequest()
        } else {
            location.getCurrentLocation(onLocationReceived = { lat, lon ->
                viewModel.getHourlyWeather(lat, lon)
            }, onError = { error ->
                Toast.makeText(context, "Error getting location: $error", Toast.LENGTH_SHORT).show()
            })
        }
    }
    when (state) {
        is HomeUiState.Loading -> LoadingState()

        is HomeUiState.Success -> HomeScreenBody(state.data, onReloadClick)

        is HomeUiState.Error -> {
            Toast.makeText(context, "Error: ${state.message}", Toast.LENGTH_SHORT).show()
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview()
@Composable
fun HomeScreenPreview() {
    GowakAppTheme {
        AppBackgroundColor {
            HomeScreenBody(onReloadClick = {})
        }
    }
}