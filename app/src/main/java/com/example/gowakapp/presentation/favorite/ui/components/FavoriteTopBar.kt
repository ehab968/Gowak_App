package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun FavoriteTopBar() {
    Text(
        text = "Favorites",
        style = AppTextStyles.font28WhiteSemiBold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        textAlign = TextAlign.Center
    )
}