package com.example.gowakapp.presentation.splash.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
public fun LoadingSection() {
    LinearProgressIndicator(
        modifier = Modifier
            .fillMaxWidth(0.7f)
            .height(6.dp),
        color = Color.White,
        trackColor = Color.White.copy(alpha = 0.2f)
    )
}