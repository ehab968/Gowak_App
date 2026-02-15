package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppColors

@Composable
fun HomeBarBox(imageVector: ImageVector) {
    Box(
        Modifier
            .size(40.dp)
            .background(color = AppColors.White.copy(0.3f), shape = RoundedCornerShape(5.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = "",
            tint = AppColors.White
        )
    }
}