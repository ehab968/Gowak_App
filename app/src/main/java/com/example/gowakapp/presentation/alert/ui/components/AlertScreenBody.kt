package com.example.gowakapp.presentation.alert.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.data.model.WeatherAlertEntity

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AlertScreenBody(weatherAlertList: List<WeatherAlertEntity>, onDeleteClick: (Long) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(weatherAlertList) { weatherAlertEntity ->
            AlertItem(weatherAlertEntity, onDeleteClick = { onDeleteClick(weatherAlertEntity.id) })
        }
    }
}