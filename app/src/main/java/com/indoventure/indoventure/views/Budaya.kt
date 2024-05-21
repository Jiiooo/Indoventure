package com.indoventure.indoventure.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.views.components.BudayaItem
import com.indoventure.indoventure.views.components.RekomendasiItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Budaya(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Destinasi> = DummyData.ListDestinasi,
) {
    Scaffold(
    topBar = {
        TopAppBar(
            title = {
                Text(
                    text = "Berita"
                )
            },
//            navigationIcon = {
//                IconButton(onClick = onBackClick) {
//                    Icon(
//                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                        contentDescription = "Arrow Back"
//                    )
//                }
//            }
        )
    },
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.padding(it)
        ) {
            item {
                LazyRow(
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = modifier
                ) {
                    items(desti, key = { it.id }) {
                        RekomendasiItem(destinasi = it) { mentorId ->
                            navController.navigate(Screen.Detail.route + "/$mentorId")
                        }
                    }
                }
            }
        }
        LazyVerticalGrid(
                    contentPadding = PaddingValues(5.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    columns = GridCells.Adaptive(140.dp),
                    modifier = modifier.fillMaxSize()
                ){
                    items(desti, key = { it.id }){
                        BudayaItem(destinasi = it, modifier = Modifier) { id ->
                            navController.navigate(Screen.Detail.route + "/$id")
                        }
                    }
        }}
    }
}
