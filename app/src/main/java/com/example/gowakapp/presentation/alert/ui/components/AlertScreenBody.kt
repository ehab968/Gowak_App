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
import com.example.gowakapp.presentation.alert.viewmodel.AlertState

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AlertScreenBody(state: AlertState.Success) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(state.data) { weatherAlertEntity ->
            AlertItem(weatherAlertEntity)
        }
    }
}