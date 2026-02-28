package com.example.gowakapp.presentation.alert.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.alerts.AlertType
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.core.utils.AppConstants
import com.example.gowakapp.core.utils.alertTimeFormat
import com.example.gowakapp.data.model.WeatherAlertEntity
import com.example.gowakapp.ui.theme.ColorManager

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AlertItem(weatherAlertEntity: WeatherAlertEntity, onDeleteClick: () -> Unit) {
    val local = LocalConfiguration.current.locales[0]
    val startTime = alertTimeFormat(weatherAlertEntity.startTime, local)
    val endTime = alertTimeFormat(weatherAlertEntity.endTime, local)
    AppCustomBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            AlertCustomIcon(
                iconId = if (weatherAlertEntity.alertType == AlertType.ALARM)
                    R.drawable.ic_alarm
                else R.drawable.ic_notification
            )


            StartFromColumn(startTime)

            AlertCustomIcon(
                if (local.language == AppConstants.ENGLISH)
                    R.drawable.ic_arrow_forward
                else R.drawable.ic_arrow_back
            )

            ToColumn(endTime)

            IconButton(onClick = onDeleteClick) {
                Icon(
                    modifier = Modifier
                        .size(27.dp),
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Alert",
                    tint = ColorManager.White,
                )
            }
        }

    }
}

@Composable
private fun AlertCustomIcon(iconId: Int) {
    Icon(
        modifier = Modifier.size(30.dp),
        painter = painterResource(id = iconId),
        contentDescription = "",
        tint = ColorManager.White,
    )
}