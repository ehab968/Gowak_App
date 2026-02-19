package com.example.gowakapp.presentation.map

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.gowakapp.core.utils.LocationHelper
import com.example.gowakapp.presentation.map.components.MapBackButton
import com.example.gowakapp.presentation.map.components.MyLocationMapButton
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen(
    onLocationSelected: (Double, Double) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val locationHelper = LocationHelper(context)

    val cameraPositionState = rememberCameraPositionState()

    var selectedLocation by remember { mutableStateOf<LatLng?>(null) }

    Box(Modifier.fillMaxSize()) {

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            onMapClick = { latLng ->
                selectedLocation = latLng
            }
        ) {

            selectedLocation?.let { location ->
                Marker(
                    state = MarkerState(position = location),
                    title = "Selected Location"
                )
            }
        }

        MapBackButton(onBack)

        MyLocationMapButton(
            locationHelper = locationHelper,
            cameraPositionState = cameraPositionState,
            context = context
        ) { newLocation ->
            selectedLocation = newLocation
        }

        Button(
            onClick = {
                selectedLocation?.let {
                    onLocationSelected(it.latitude, it.longitude)
                }
            },
            enabled = selectedLocation != null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
        ) {
            Text("Confirm Location")
        }
    }
}






