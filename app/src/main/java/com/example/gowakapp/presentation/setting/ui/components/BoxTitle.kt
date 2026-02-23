package com.example.gowakapp.presentation.setting.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.AppTextStyles
import com.example.gowakapp.ui.theme.ColorManager

@Composable
fun BoxTitle(boxTitle: String, iconId: Int) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, start = 16.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            modifier = Modifier.size(24.dp),
            painter = painterResource(id = iconId),
            contentDescription = "Temperature Icon",
            tint = ColorManager.White
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            boxTitle,
            style = AppTextStyles.font24WhiteSemiBold,
        )
    }
}