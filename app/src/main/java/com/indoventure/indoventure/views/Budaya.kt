package com.indoventure.indoventure.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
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
                    Text(text = "Rekomendasi")
                },
                actions = {
//                    IconButton(onClick = { shareItem(context) }) {
//                        Icon(
//                            imageVector = Icons.Default.Share, contentDescription = stringResource(
//                                id = R.string.menu_share
//                            )
//                        )
//                    }
                }
            )
        },
        modifier = modifier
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
//            LazyVerticalGrid(
//                    contentPadding = PaddingValues(16.dp),
//                    verticalArrangement = Arrangement.spacedBy(16.dp),
//                    horizontalArrangement = Arrangement.spacedBy(16.dp),
//                    columns = GridCells.Adaptive(140.dp),
//                    modifier = modifier.fillMaxSize()
//                ){
//                    items(desti, key = { it.id }){
//                        BudayaItem(destinasi = it, modifier = Modifier.padding(horizontal = 16.dp)) { id ->
//                            navController.navigate(Screen.Detail.route + "/$id")
//                        }
//                    }
//                }
            items(desti, key = { it.id }){
                BudayaItem(destinasi = it, modifier = Modifier) { id ->
                    navController.navigate(Screen.Detail.route + "/$id")
                }
            }
        }
    }
}
