package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.ColorManager

@Composable
fun OtherCitiesText() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Other Cities", style = AppTextStyles.font16SemiWhiteSemiBold)
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Add Icon",
            tint = ColorManager.SemiWhite
        )
    }
}