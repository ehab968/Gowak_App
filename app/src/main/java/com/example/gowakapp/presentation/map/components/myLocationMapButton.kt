package com.example.gowakapp.presentation.map.components

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.utils.LocationHelper
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun BoxScope.MyLocationMapButton(
    locationHelper: LocationHelper,
    cameraPositionState: CameraPositionState,
    context: Context,
    onLocationSelected: (LatLng) -> Unit
) {

    FloatingActionButton(
        onClick = {
            locationHelper.getCurrentLocation(
                onLocationReceived = { lat, lon ->
                    val myLocation = LatLng(lat, lon)

                    onLocationSelected(myLocation)

                    CoroutineScope(Dispatchers.Main).launch {
                        cameraPositionState.animate(
                            CameraUpdateFactory.newLatLngZoom(myLocation, 14f)
                        )
                    }
                },
                onError = { error ->
                    Toast.makeText(
                        context,
                        "Error getting location: $error",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        },
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(start = 16.dp, bottom = 32.dp),
    ) {
        Icon(Icons.Default.LocationOn, contentDescription = null)
    }
}
