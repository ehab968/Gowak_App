package com.example.gowakapp.presentation.favorite.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun NoFavScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier.size(350.dp),
        ) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(id = R.drawable.no_fav_picturee),
                contentDescription = stringResource(R.string.no_internet)
            )
        }

        Text(
            text = stringResource(R.string.no_favorites_yet),
            style = AppTextStyles.font24WhiteSemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.start_adding_your_favorite_items_to_see_them_here),
            style = AppTextStyles.font14SemiWhiteSemiBold.copy(
                fontWeight = FontWeight.Normal
            )
        )

    }
}


