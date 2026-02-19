package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TemperatureRangeBar(
    minTemp: Float,
    maxTemp: Float,
    dayMin: Float,
    dayMax: Float,
    modifier: Modifier = Modifier
) {

    val totalRange = maxTemp - minTemp

    if (totalRange <= 0f) return

    val startPercent = (dayMin - minTemp) / totalRange
    val widthPercent = (dayMax - dayMin) / totalRange

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(5.dp)
            .background(
                Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(50)
            )
    ) {

        val barWidth = maxWidth

        Box(
            modifier = Modifier
                .width(barWidth * widthPercent)
                .fillMaxHeight()
                .offset(x = barWidth * startPercent)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF6DD5FA),
                            Color(0xFFFFD93D)
                        )
                    ),
                    shape = RoundedCornerShape(50)
                )
        )
    }
}

