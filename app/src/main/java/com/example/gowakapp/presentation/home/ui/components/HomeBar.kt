package com.example.gowakapp.presentation.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun HomeBar(onReloadClick: () -> Unit, onFavoriteClick: () -> Unit, isFav: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        HomeBarBox(
            if (isFav) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
            onClick = onFavoriteClick
        )
        Text(stringResource(R.string.gowak), style = AppTextStyles.font28WhiteSemiBold)
        HomeBarBox(Icons.Filled.Refresh, onClick = onReloadClick)
    }
}