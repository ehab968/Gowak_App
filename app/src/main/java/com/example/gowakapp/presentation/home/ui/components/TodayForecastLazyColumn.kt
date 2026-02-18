package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.components.AppCustomBox

@Composable
fun TodayForecastLazyColumn() {
    AppCustomBox(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            repeat(7) {
                TodayForecastItem()
            }
        }
    }
}