package com.indoventure.indoventure.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

enum class MapTypeOption { NORMAL, TERRAIN, SATELLITE, HYBRID }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapsScreen() {
    val navController = rememberNavController()
    var expanded by remember { mutableStateOf(false) }
    var selectedMapTypeOption by remember { mutableStateOf(MapTypeOption.NORMAL) }
    var properties by remember {
        mutableStateOf(
            when (selectedMapTypeOption) {
                MapTypeOption.NORMAL -> MapProperties(mapType = MapType.NORMAL)
                MapTypeOption.TERRAIN -> MapProperties(mapType = MapType.TERRAIN)
                MapTypeOption.SATELLITE -> MapProperties(mapType = MapType.SATELLITE)
                MapTypeOption.HYBRID -> MapProperties(mapType = MapType.HYBRID)
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Maps") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "icon back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { expanded = true }) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Options"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        MapTypeOption.values().forEach { option ->
                            DropdownMenuItem(
                                onClick = {
                                    selectedMapTypeOption = option
                                    properties = when (selectedMapTypeOption) {
                                        MapTypeOption.NORMAL -> MapProperties(mapType = MapType.NORMAL)
                                        MapTypeOption.TERRAIN -> MapProperties(mapType = MapType.TERRAIN)
                                        MapTypeOption.SATELLITE -> MapProperties(mapType = MapType.SATELLITE)
                                        MapTypeOption.HYBRID -> MapProperties(mapType = MapType.HYBRID)
                                    }
                                    expanded = false
                                },
                                text = { Text(text = option.name) }
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            val infiniteLearning = LatLng(-7.607576544664604, 110.20368720031041)
            val glints = LatLng(1.1856814467765218, 104.10192439711824)
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(infiniteLearning, 20f)
            }

            var uiSettings by remember { mutableStateOf(MapUiSettings(zoomControlsEnabled = true)) }

            GoogleMap(
                modifier =
                Modifier.fillMaxSize(), // Ensure the GoogleMap fills the entire Box
                cameraPositionState = cameraPositionState,
                properties = properties,
                uiSettings = uiSettings
            ) {
                Marker(
                    state = MarkerState(position = infiniteLearning),
                    title = "Infinite Learning"
                )
                Marker(
                    state = MarkerState(position = glints),
                    title = "Glints Batam"
                )
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
private fun MapsPrev() {
    MapsScreen()
}
