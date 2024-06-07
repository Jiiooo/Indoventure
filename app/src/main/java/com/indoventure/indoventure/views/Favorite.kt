package com.indoventure.indoventure.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.ui.theme.poppinsFontFamily
import com.indoventure.indoventure.views.components.BudayaItem


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Favorite(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Destinasi> = DummyData.ListDestinasi,
){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Favorite",textAlign = TextAlign.Center,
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
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(it)
        ) {
            Column(
                modifier = Modifier.height(410.dp)
            ) {
                Text("Budaya",
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight(700),
                        color = Color(0xFFFFFFFF)
                    ), modifier = Modifier
                        .size(170.dp, 30.dp)
                        .clip(RoundedCornerShape(0.dp, 0.dp, 25.dp, 0.dp))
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
                                )
                            }
                        })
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
                }
            }
            Column(
                modifier = Modifier
                    .height(400.dp)
                    .padding(top = 20.dp)
            ) {
                Text("Pantai",
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontFamily = poppinsFontFamily,
                        fontWeight = FontWeight(700),
                        color = Color(0xFFFFFFFF)
                    ), modifier = Modifier
                        .size(170.dp, 30.dp)
                        .clip(RoundedCornerShape(0.dp, 0.dp, 25.dp, 0.dp))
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
                                )
                            }
                        })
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
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun FavoritePreview(){
    Favorite(navController = NavController(LocalContext.current))
}