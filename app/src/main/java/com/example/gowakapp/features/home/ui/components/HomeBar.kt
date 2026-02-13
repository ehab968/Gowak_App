package com.example.gowakapp.features.home.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gowakapp.features.home.ui.HomeBarBox
import com.example.gowakapp.ui.theme.font16SemiWhiteSemiBold

@Composable
fun HomeBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        HomeBarBox(Icons.Outlined.LocationOn)
        Text("Gowak", style = font16SemiWhiteSemiBold.copy(fontSize = 28.sp))
        HomeBarBox(Icons.Filled.Refresh)
    }
}