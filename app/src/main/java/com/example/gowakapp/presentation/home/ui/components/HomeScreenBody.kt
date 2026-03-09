package com.example.gowakapp.presentation.home.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.data.model.DailyForecastResponse
import com.example.gowakapp.data.model.HourlyForecastResponse

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreenBody(
    hourlyForecastResponse: HourlyForecastResponse? = null,
    dailyForecastResponse: DailyForecastResponse,
    onReloadClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    isFav: Boolean,
    onMapClick: () -> Unit,
    windUnit: String,
    tempUnits: String
) {

    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            HomeBar(onReloadClick = onReloadClick, onFavoriteClick = onFavoriteClick, isFav = isFav)
            Spacer(modifier = Modifier.height(24.dp))
            TemperatureSection(
                hourlyForecastResponse!!.forecastList[0],
                dailyForecastResponse.list.first(),
                hourlyForecastResponse.city,
                tempUnits = tempUnits
            )
            Spacer(modifier = Modifier.height(24.dp))
            TemperatureDetailsSection(hourlyForecastResponse.forecastList[0], windUnit)
            Spacer(modifier = Modifier.height(30.dp))
            HourlySection(hourlyForecastResponse, tempUnits)
            Spacer(modifier = Modifier.height(30.dp))
            DaysForecastSection(dailyForecastResponse, tempUnits)
            Spacer(modifier = Modifier.height(80.dp))
//            OtherCitiesSection()
//            Spacer(modifier = Modifier.height(80.dp))
        }
        MapFloatingButton(onMapClick)
    }
}