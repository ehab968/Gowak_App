package com.example.gowakapp.features.home.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gowakapp.core.components.AppCustomBox
import com.example.gowakapp.ui.theme.font14SemiWhiteSemiBold
import com.example.gowakapp.ui.theme.font16WhiteSemiBold

@Composable
fun OtherCitiesItem() {
    AppCustomBox(
        modifier = Modifier
            .height(60.dp)
            .width(170.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                modifier = Modifier.size(45.dp),
                contentScale = ContentScale.Crop,
                painter = painterResource(id = com.example.gowakapp.R.drawable.cloud_rain),
                contentDescription = "Weather Icon"
            )
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.fillMaxHeight()
            ) {
                Text("Delhi", style = font16WhiteSemiBold.copy(fontSize = 18.sp))
                Spacer(modifier = Modifier.height(2.dp))
                Text("Sunny", style = font14SemiWhiteSemiBold)
            }
            Text("30°", style = font16WhiteSemiBold.copy(fontSize = 18.sp))

        }
    }
}