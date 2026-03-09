package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.gowakapp.R
import com.example.gowakapp.core.utils.formatNumber
import com.example.gowakapp.data.model.FavoriteModel
import com.example.gowakapp.ui.theme.AppTextStyles
import formatTemperature

@Composable
fun WeatherImageCard(favItem: FavoriteModel, onClick: () -> Unit, tempUnit: String) {
    val locale = LocalConfiguration.current.locales[0]
    val favTemp = formatNumber(favItem.temperature.toInt(), locale)
    val favMinTemp = formatNumber(favItem.low.toInt(), locale)
    val favMaxTemp = formatNumber(favItem.high.toInt(), locale)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {

        Image(
            painter = painterResource(id = R.drawable.custom_rectangle),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.FillBounds,
            alpha = 0.7f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                formatTemperature(favTemp, tempUnit, 28.sp),
                style = AppTextStyles.font72WhiteBold
            )


            Column {

                Text(
                    text = stringResource(R.string.h) + formatTemperature(
                        favMaxTemp,
                        tempUnit
                    ) + "  " +
                            stringResource(R.string.l) + formatTemperature(favMinTemp, tempUnit),
                    style = AppTextStyles.font16SemiWhiteSemiBold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(favItem.name, style = AppTextStyles.font18WhiteSemiBold)

                    Text(
                        text = favItem.description,
                        style = AppTextStyles.font16SemiWhiteSemiBold
                    )
                }

            }


        }
        AsyncImage(
            model = "https://openweathermap.org/img/wn/${favItem.weatherIcon}@2x.png",
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.TopEnd),
            error = painterResource(R.drawable.rainy_weather),
            fallback = painterResource(R.drawable.rainy_weather)
        )
    }
}