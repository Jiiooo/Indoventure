package com.indoventure.indoventure.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.indoventure.indoventure.R
import com.indoventure.indoventure.views.components.HomeItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    navController: NavController,
    modifier: Modifier = Modifier,
//    beritas: List<Berita> = DummyData.berita,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Berita"
                    )
                }
            )
        }
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.padding(it)
        ) {
//            item {
//                LazyRow(
//                    contentPadding = PaddingValues(16.dp),
//                    horizontalArrangement = Arrangement.spacedBy(8.dp),
//                    modifier = modifier
//                ) {
//                    items(beritas, key = { it.id }) {
//                        Item1(berita1 = it) { id ->
//                            navController.navigate(Screen.Detail.route + "/$id")
//                        }
//                    }
//                }
//            }
//            items(beritas, key = { it.id }) {
//                Item2(berita2 = it, modifier = Modifier.padding(horizontal = 16.dp)) { id ->
//                    navController.navigate(Screen.Detail.route + "/$id")
//                }
//            }
        }
    }
}
