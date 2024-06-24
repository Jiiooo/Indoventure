package com.indoventure.indoventure.views

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun MapsScreen(
    modifier: Modifier = Modifier,
    isFullScreen: Boolean = false,
    onFullScreenToggle: () -> Unit
) {
    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    val lokasi = LatLng(-7.7520169084993595, 110.4914620341562)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(lokasi, 17f)
    }

    val properties = MapProperties(
        mapType = MapType.HYBRID,
        isMyLocationEnabled = checkLocationPermission(context)
    )
    val uiSettings = remember {
        MapUiSettings(
            zoomControlsEnabled = true,
            myLocationButtonEnabled = false  // Disable the default button
        )
    }

    Box(modifier = if (isFullScreen) Modifier.fillMaxSize() else modifier) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = properties,
            uiSettings = uiSettings
        ) {
            Marker(
                state = MarkerState(position = lokasi),
                title = "Candi Borobudur"
            )
        }
        if (isFullScreen) {
            IconButton(
                onClick = onFullScreenToggle,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back", tint = Color.White, modifier = Modifier.size(30.dp))
            }
        }
        Button(colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF056D8A)),
            onClick = onFullScreenToggle,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            if (isFullScreen) {
                Text(text = "Exit Fullscreen")
                Icon(imageVector = Icons.Default.FullscreenExit, contentDescription = "Exit Fullscreen")
            } else {
                Text(text = "Fullscreen")
                Icon(imageVector = Icons.Default.Fullscreen, contentDescription = "Fullscreen")
            }
        }
        FloatingActionButton(containerColor = Color(0xFF056D8A),
            onClick = {
                if (checkLocationPermission(context)) {
                    fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                        location?.let {
                            val currentLatLng = LatLng(it.latitude, it.longitude)
                            cameraPositionState.position = CameraPosition.fromLatLngZoom(currentLatLng, 17f)
                        } ?: run {
                            Toast.makeText(context, "Unable to fetch location", Toast.LENGTH_SHORT).show()
                        }
                    }
                } else {
                    Toast.makeText(context, "Location permission not granted", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Icon(imageVector = Icons.Default.MyLocation, contentDescription = "My Location", modifier = Modifier.size(25.dp),tint = Color.White)
        }
    }
}

fun checkLocationPermission(context: android.content.Context): Boolean {
    return ActivityCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        context,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
}
