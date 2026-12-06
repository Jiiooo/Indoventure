@file:OptIn(ExperimentalMaterial3Api::class)

package com.indoventure.indoventure.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.TravelExplore
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Category
import com.indoventure.indoventure.data.Destination
import com.indoventure.indoventure.data.DestinationData
import com.indoventure.indoventure.data.Favorites
import com.indoventure.indoventure.ui.components.BackTopBar
import com.indoventure.indoventure.ui.components.DestinationCard
import com.indoventure.indoventure.ui.components.EmptyState

@Composable
fun CategoryScreen(category: Category, onBack: () -> Unit, onDestination: (Int) -> Unit) {
    val destinations = DestinationData.byCategory(category)
    Scaffold(topBar = { BackTopBar(stringResource(category.label), onBack) }) { padding ->
        if (destinations.isEmpty()) {
            EmptyState(
                Icons.Outlined.TravelExplore,
                stringResource(R.string.empty_category_title),
                stringResource(R.string.empty_category_body),
                Modifier.fillMaxSize().padding(padding),
            )
        } else {
            DestinationList(destinations, onDestination, Modifier.padding(padding))
        }
    }
}

@Composable
fun FavoritesScreen(onDestination: (Int) -> Unit, onExplore: () -> Unit) {
    val destinations = Favorites.all()
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.menu_suka)) }) },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        if (destinations.isEmpty()) {
            EmptyState(
                Icons.Outlined.FavoriteBorder,
                stringResource(R.string.empty_favorites_title),
                stringResource(R.string.empty_favorites_body),
                Modifier.fillMaxSize().padding(padding),
            ) {
                Button(onClick = onExplore) { Text(stringResource(R.string.explore)) }
            }
        } else {
            DestinationList(destinations, onDestination, Modifier.padding(padding))
        }
    }
}

@Composable
private fun DestinationList(
    destinations: List<Destination>,
    onDestination: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        items(destinations, key = { it.id }) {
            DestinationCard(it, onClick = { onDestination(it.id) })
        }
    }
}
