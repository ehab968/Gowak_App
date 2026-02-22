package com.example.gowakapp.core.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.gowakapp.ui.theme.ColorManager

@Composable
public fun AppSnackBar(snackBarHostState: SnackbarHostState) {
    SnackbarHost(hostState = snackBarHostState) { data ->
        Snackbar(
            snackbarData = data,
            containerColor = ColorManager.ContainerColor,
            contentColor = ColorManager.White,
            actionColor = ColorManager.White,
            shape = RoundedCornerShape(16.dp)
        )
    }
}