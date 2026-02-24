package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R

@Composable
fun TemperatureDetailsImage(title: String) {
    Image(
        painterResource(
            id = when (title) {
                stringResource(R.string.pressure) -> R.drawable.ic_pressure
                stringResource(R.string.wind_speed) -> R.drawable.ic_wind
                stringResource(R.string.humidity) -> R.drawable.ic_hummidity
                else -> R.drawable.preciption_image
            }
        ),
        contentDescription = title,
        modifier = Modifier.size(30.dp)
    )
}