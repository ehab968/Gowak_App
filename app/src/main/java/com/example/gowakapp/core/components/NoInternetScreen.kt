package com.example.gowakapp.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.ui.theme.AppTextStyles

@Composable
fun NoInternetScreen(
    onRetry: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                modifier = Modifier.size(260.dp),
                painter = painterResource(id = R.drawable.no_internet_image1),
                contentScale = ContentScale.Crop,
                contentDescription = stringResource(R.string.no_internet),
            )


            Text(
                text = stringResource(R.string.no_internet_connection),
                style = AppTextStyles.font24WhiteSemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.please_check_your_connection_and_try_again),
                style = AppTextStyles.font16SemiWhiteSemiBold.copy(
                    fontWeight = FontWeight.Normal
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onRetry,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7A5FC2),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .height(52.dp)
                    .fillMaxWidth(0.6f)
            ) {
                Text(
                    text = stringResource(R.string.retry),
                    style = AppTextStyles.font16WhiteSemiBold
                )
            }
        }
    }
}


@Preview
@Composable
fun NoInternetScreenPreview() {
    NoInternetScreen(onRetry = {})
}

