package com.example.gowakapp.presentation.setting.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.ColorManager

@Composable
fun RadioButtonItem(text: String, selected: Boolean, onClick: () -> Unit = {}) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = ColorManager.White,
                unselectedColor = ColorManager.White.copy(alpha = 0.5f)
            )
        )
        Text(
            text,
            style = if (selected) AppTextStyles.font16WhiteMedium else AppTextStyles.font16SemiWhiteNormal
        )
    }
}