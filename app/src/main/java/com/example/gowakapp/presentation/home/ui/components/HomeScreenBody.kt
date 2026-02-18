package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.components.AppBackgroundColor
import com.example.gowakapp.data.model.HourlyForecastResponse
import com.example.gowakapp.ui.theme.GowakAppTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreenBody(
    hourlyForecastResponse: HourlyForecastResponse? = null,
    onReloadClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        HomeBar(onReloadClick = onReloadClick)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(24.dp))
            TemperatureSection(
                hourlyForecastResponse!!.forecastList[0],
                hourlyForecastResponse.city
            )
            Spacer(modifier = Modifier.height(24.dp))
            TemperatureDetailsSection(hourlyForecastResponse.forecastList[0])
            Spacer(modifier = Modifier.height(30.dp))
            HourlySection(hourlyForecastResponse)
            Spacer(modifier = Modifier.height(30.dp))
            DaysForecastSection()
            Spacer(modifier = Modifier.height(30.dp))
            OtherCitiesSection()
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview()
@Composable
fun HomeScreenBodyPreview() {
    GowakAppTheme {
        AppBackgroundColor {
            DaysForecastSection()
        }
    }
}