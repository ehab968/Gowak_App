package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.data.model.ForecastItem

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HourlyForecastLazyRow(forecastList: List<ForecastItem>, tempUnits: String) {

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {

        items(forecastList) { forecastItem ->
            HourlyForecastItem(forecastItem, tempUnits)
        }
    }
}