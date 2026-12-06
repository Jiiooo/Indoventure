@file:OptIn(ExperimentalMaterial3Api::class)

package com.indoventure.indoventure.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Category
import com.indoventure.indoventure.data.DestinationData
import com.indoventure.indoventure.ui.components.BrandName
import com.indoventure.indoventure.ui.components.DestinationCard

private val Category.icon: ImageVector
    get() = when (this) {
        Category.CULTURE -> Icons.Outlined.Museum
        Category.NATURE -> Icons.Outlined.Park
        Category.BEACH -> Icons.Outlined.BeachAccess
        Category.RELIGIOUS -> Icons.Outlined.AccountBalance
        Category.SHOPPING -> Icons.Outlined.ShoppingBag
        Category.CULINARY -> Icons.Outlined.Restaurant
        Category.SPORT -> Icons.Outlined.SportsSoccer
        Category.AMUSEMENT -> Icons.Outlined.Attractions
        Category.LODGING -> Icons.Outlined.Hotel
    }

@Composable
fun HomeScreen(onDestination: (Int) -> Unit, onCategory: (Category) -> Unit, onChat: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { BrandName() }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onChat) {
                Icon(Icons.AutoMirrored.Filled.Chat, stringResource(R.string.open_chat))
            }
        },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item { SectionTitle(stringResource(R.string.categories)) }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(Category.entries) { category ->
                        AssistChip(
                            onClick = { onCategory(category) },
                            label = { Text(stringResource(category.label)) },
                            leadingIcon = { Icon(category.icon, null, Modifier.size(18.dp)) },
                        )
                    }
                }
            }
            item { SectionTitle(stringResource(R.string.home_heading)) }
            items(DestinationData.featured, key = { it.id }) {
                DestinationCard(it, onClick = { onDestination(it.id) }, modifier = Modifier.padding(horizontal = 16.dp))
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .semantics { heading() },
    )
}
