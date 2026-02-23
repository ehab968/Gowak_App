package com.example.gowakapp.presentation.setting.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun LanguageBoxTitle() {
    Text(
        "Language",
        style = AppTextStyles.font24WhiteSemiBold,
        modifier = Modifier.padding(
            top = 16.dp,
            start = 16.dp,
            bottom = 8.dp
        )
    )
}