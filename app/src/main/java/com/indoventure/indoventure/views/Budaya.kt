package com.indoventure.indoventure.views

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.ShareLocation
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.data.model.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.data.model.Budaya
import com.indoventure.indoventure.views.components.BudayaItem2
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPagerApi::class)
@Composable
fun Budaya(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Budaya> = DummyData.ListBudaya,
) {
    val images = listOf(
        R.drawable.prambanan1,
        R.drawable.sambisari1,
        R.drawable.affandi1,
    )
    val pagerState = rememberPagerState(
        pageCount =
        images.size
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(2000)
            val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.scrollToPage(nextPage)
        }
    }
    val scope = rememberCoroutineScope()

    Scaffold(
    topBar = {
        TopAppBar(
            title = {
                Text(
                    text = "Rekomendasi"
                )
            },
            navigationIcon = {
                IconButton(onClick =  {navController.navigateUp() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Arrow Back"
                    )
                }
            }
        )
    },
        modifier = modifier
    ) {
        Column(
            modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
        Box(modifier = modifier.wrapContentSize()) {
            HorizontalPager(
                state = pagerState,
                modifier
                    .wrapContentSize()
                    .padding(top = 70.dp,)

            ) { currentPage ->
                Card(
                    modifier = modifier
                        .width(320.dp)
                        .height(250.dp)
                        .padding(horizontal = 10.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Image(
                            painter = painterResource(id = images[currentPage]),
                            contentDescription = "First view",
                            contentScale = ContentScale.Crop,
                            modifier = modifier
                                .size(320.dp, 180.dp)

                        )
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier
                                .width(250.dp)
                                .padding(top = 10.dp)
                        ) {
                            Text(
                                text = "Kategori",
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 7
                            )
                            Icon(imageVector = Icons.Default.StarBorder, contentDescription = "Star")
                        }
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(250.dp)
                                .padding(top = 10.dp)
                        ) {
                            Text(
                                text = "Name",
                                textAlign = TextAlign.Center,
                                maxLines = 7
                            )
                            Text(
                                "Selengkapnya",
                                textAlign = TextAlign.Center,
                                modifier = Modifier
//                                    .clickable { onItemClicked(destinasi.id)}
                                    .size(150.dp, 25.dp)
                                    .offset(x = 20.dp)
                                    .clip(RoundedCornerShape(15.dp))
                                    .drawWithCache {
                                        val brush = Brush.linearGradient(
                                            listOf(
                                                Color(0xFF9E82F0),
                                                Color(0xFF42A5F5)
                                            )
                                        )
                                        onDrawBehind {
                                            drawRoundRect(
                                                brush,
                                                cornerRadius = CornerRadius(5.dp.toPx())
                                            )
                                        }
                                    }
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(250.dp)
                                .padding(top = 15.dp)
                        ) {
                            Icon(imageVector = Icons.Outlined.ShareLocation, contentDescription = "Star")
                            Text(
                                text = "Lokasi",
                                maxLines = 7
                            )
                        }

                    }
                }
            }
        }
            PageIndicator(
                pageCount = images.size,
                currentPage = pagerState.currentPage,
                modifier = modifier
            )
            Row(
                horizontalArrangement = Arrangement.Start,
                modifier = modifier
                    .width(300.dp)
            ) {
                Text(text = "Budaya",
                    fontSize = 30.sp,
                    fontWeight = FontWeight(700)
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                LazyColumn(
                    modifier = modifier.padding(it)
                ) {}
                LazyVerticalGrid(
                    contentPadding = PaddingValues(5.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    columns = GridCells.Adaptive(140.dp),
                    modifier = modifier.fillMaxSize()
                ){
                    items(desti, key = { it.id }){
                        BudayaItem2(budaya = it, modifier = Modifier) { id ->
                            navController.navigate(Screen.Detail1.route + "/$id")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PageIndicator(pageCount: Int, currentPage: Int, modifier: Modifier) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        repeat(pageCount){
            IndicatorDots(isSelected = it == currentPage, modifier= modifier)
        }
    }
}

@Composable
fun IndicatorDots(isSelected: Boolean, modifier: Modifier) {
    val size = animateDpAsState(targetValue = if (isSelected) 12.dp else 10.dp, label = "")
    Box(modifier = modifier
        .padding(15.dp)
        .size(size.value)
        .clip(CircleShape)
        .background(if (isSelected) Color(0xff373737) else Color(0xA8373737))
    )
}

@Preview
@Composable
fun PreviewBudayaScreen() {
    val dummyNavController = rememberNavController()
    val dummyBudayaList = listOf(
        Budaya(id = 1, name = "Tari Kecak", kategori = "Tarian Tradisional", photos = listOf(R.drawable.prambanan1,R.drawable.prambanan2,R.drawable.prambanan3), detail = "", lokasi = ""),
        Budaya(id = 2, name = "Wayang Kulit", kategori = "Pertunjukan Seni", photos = listOf(R.drawable.prambanan1,R.drawable.prambanan2,R.drawable.prambanan3), detail = "", lokasi = "")
    )

    Budaya(navController = dummyNavController, desti = dummyBudayaList)
}