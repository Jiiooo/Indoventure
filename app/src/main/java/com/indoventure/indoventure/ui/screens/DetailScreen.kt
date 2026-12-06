@file:OptIn(ExperimentalFoundationApi::class)

package com.indoventure.indoventure.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.TravelExplore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Destination
import com.indoventure.indoventure.ui.components.BackTopBar
import com.indoventure.indoventure.ui.components.EmptyState
import com.indoventure.indoventure.ui.components.FavoriteButton
import com.indoventure.indoventure.ui.components.LocationRow

@Composable
fun DetailScreen(destination: Destination?, onBack: () -> Unit) {
    Scaffold(topBar = { BackTopBar(destination?.name.orEmpty(), onBack) }) { padding ->
        if (destination == null) {
            EmptyState(
                Icons.Outlined.TravelExplore,
                stringResource(R.string.not_found_title),
                stringResource(R.string.not_found_body),
                Modifier.fillMaxSize().padding(padding),
            )
        } else {
            DetailContent(destination, Modifier.padding(padding))
        }
    }
}

@Composable
private fun DetailContent(destination: Destination, modifier: Modifier = Modifier) {
    var tab by rememberSaveable { mutableIntStateOf(0) }
    val titles = listOf(R.string.tab_about, R.string.tab_location, R.string.tab_reviews)

    Column(modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = tab) {
            titles.forEachIndexed { index, title ->
                Tab(selected = tab == index, onClick = { tab = index }, text = { Text(stringResource(title)) })
            }
        }
        when (tab) {
            0 -> About(destination)
            // Peta tidak diletakkan di dalam kontainer gulir agar gestur geser/zoom tidak bentrok.
            1 -> DestinationMap(destination, Modifier.fillMaxSize())
            else -> EmptyState(
                Icons.Outlined.RateReview,
                stringResource(R.string.empty_reviews_title),
                stringResource(R.string.empty_reviews_body),
                Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun About(destination: Destination) {
    val pager = rememberPagerState { destination.photos.size }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        HorizontalPager(state = pager) { page ->
            Image(
                painter = painterResource(destination.photos[page]),
                contentDescription = stringResource(R.string.photo_description, page + 1, destination.name),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(300.dp),
            )
        }
        if (destination.photos.size > 1) {
            Text(
                "${pager.currentPage + 1} / ${destination.photos.size}",
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp),
            )
        }
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        stringResource(destination.category.label),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(destination.name, style = MaterialTheme.typography.headlineSmall)
                    LocationRow(destination.location)
                }
                FavoriteButton(destination)
            }
            Text(destination.detail, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
