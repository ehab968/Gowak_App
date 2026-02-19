package com.example.gowakapp.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.gowakapp.R

@Composable
public fun BoxScope.AppBackgroundImage() {
    Image(
        painter = painterResource(R.drawable.app_background),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .align(Alignment.TopCenter)
            .graphicsLayer {
                blendMode = BlendMode.Softlight
            },
        contentScale = ContentScale.Crop,
    )
}