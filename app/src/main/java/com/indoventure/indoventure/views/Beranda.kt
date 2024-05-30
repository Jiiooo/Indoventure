package com.indoventure.indoventure.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.views.components.BerandaItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Beranda(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Destinasi> = DummyData.ListDestinasi,
) {
    val showMenu = remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }
    var items = remember {
        mutableStateListOf(
            "Jogja",
            "Semarang"
        )
    }

    Scaffold(
        topBar = {
            SearchBar(
                modifier = modifier
                    .width(300.dp)
                    .padding(start = 10.dp, bottom = 10.dp),
                query = text,
                onQueryChange = { text = it},
                onSearch = {
                    items.add(text)
                    active = false
                    text = ""},
                active = active,
                onActiveChange = {active = it},
                placeholder = { Text(text = "Search")},
                leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = "Search")},
                trailingIcon = { if (active) {
                    Icon(
                        modifier = Modifier.clickable {
                            if (text.isEmpty()){
                                text = ""
                            } else{
                                active = false
                            }
                        },
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close"
                    )
                }
                }
            ) {
                items.forEach {
                    Row(modifier = Modifier.padding(all = 14.dp)){
                        Icon(
                            modifier = Modifier.padding(all = 14.dp),
                            imageVector = Icons.Default.History,
                            contentDescription = "History"
                        )
                        Text(text = it)
                    }
                }
            }
            TopAppBar(
                title = {},
                actions = {
                    IconButton(onClick = {showMenu.value = true}) {
                        Icon(imageVector = Icons.Default.FilterList, contentDescription = "Menu")
                    }
                    DropdownMenu(
                        expanded = showMenu.value,
                        onDismissRequest = { showMenu.value = false }) {
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Situs Budaya") },
                            onClick = { navController.navigate(Screen.Budaya.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Cagar Alam") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Pantai") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Wisata Religi") },
                            onClick = { /*TODO*/ }
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.padding(it)
        ) {
            items(desti, key = { it.id }){
                BerandaItem(destinasi = it, modifier = Modifier.padding(horizontal = 16.dp)) { id ->
                navController.navigate(Screen.Detail.route + "/$id")
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun BerandaPreview() {
    val navController = rememberNavController()
    Beranda(navController = navController)
}
