package com.example.gowakapp.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.BoxEndColor
import com.example.gowakapp.ui.theme.BoxStartColor

@Composable
fun AppCustomBox(modifier: Modifier, content: @Composable () -> Unit) {
    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to BoxStartColor.copy(alpha = 0.4f),
                        1.0f to BoxEndColor.copy(alpha = 0.4f),
                    )
                ), shape = RoundedCornerShape(8.dp)
            )

    ) {
        content()
    }
}