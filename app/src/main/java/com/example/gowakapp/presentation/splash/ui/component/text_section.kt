package com.example.gowakapp.presentation.splash.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
public fun ColumnScope.TextAndLoadingSection(textVisible: Boolean) {
    AnimatedVisibility(
        visible = textVisible,
        enter = fadeIn(
            animationSpec = tween(durationMillis = 2000)
        )
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Gowak",
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Smart Weather Companion",
                color = Color(0xFFBDBDBD),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            LoadingSection()
        }
    }
}


