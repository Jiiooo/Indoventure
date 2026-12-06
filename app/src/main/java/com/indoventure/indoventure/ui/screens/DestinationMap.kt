package com.indoventure.indoventure.ui.screens

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import androidx.core.net.toUri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.indoventure.indoventure.BuildConfig
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Destination
import com.indoventure.indoventure.ui.components.EmptyState

@Composable
fun DestinationMap(destination: Destination, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    if (!BuildConfig.MAPS_CONFIGURED) {
        EmptyState(
            Icons.Outlined.Map,
            stringResource(R.string.map_unconfigured_title),
            stringResource(R.string.map_unconfigured_body),
            modifier,
        ) {
            Button(onClick = { openInMapApp(context, destination) }) {
                Text(stringResource(R.string.open_in_maps))
            }
        }
        return
    }

    var hasPermission by remember { mutableStateOf(hasLocationPermission(context)) }
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) { hasPermission = hasLocationPermission(context) }
    val position = LatLng(destination.coordinates.first, destination.coordinates.second)
    val camera = rememberCameraPositionState {
        this.position = CameraPosition.fromLatLngZoom(position, 15f)
    }

    Box(modifier) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = camera,
            // Tombol "lokasi saya" bawaan SDK aktif setelah izin diberikan.
            properties = MapProperties(mapType = MapType.HYBRID, isMyLocationEnabled = hasPermission),
        ) {
            Marker(state = rememberUpdatedMarkerState(position = position), title = destination.name)
        }
        if (!hasPermission) {
            ExtendedFloatingActionButton(
                onClick = {
                    launcher.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
                        ),
                    )
                },
                icon = { Icon(Icons.Filled.MyLocation, null) },
                text = { Text(stringResource(R.string.enable_my_location)) },
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
            )
        }
    }
}

private fun hasLocationPermission(context: Context) = listOf(
    Manifest.permission.ACCESS_FINE_LOCATION,
    Manifest.permission.ACCESS_COARSE_LOCATION,
).any { ContextCompat.checkSelfPermission(context, it) == PackageManager.PERMISSION_GRANTED }

private fun openInMapApp(context: Context, destination: Destination) {
    val (lat, lng) = destination.coordinates
    val uri = ("geo:$lat,$lng?q=" + Uri.encode(destination.name + ", " + destination.location)).toUri()
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, uri))
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, R.string.no_map_app, Toast.LENGTH_SHORT).show()
    }
}
