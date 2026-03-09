package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.data.model.DailyForecastResponse

@Composable
fun DaysForecastSection(dailyForecastResponse: DailyForecastResponse, tempUnits: String) {
    TodayText()
    Spacer(modifier = Modifier.height(10.dp))
    TodayForecastLazyColumn(dailyForecastResponse, tempUnits)
}