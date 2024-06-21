package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.data.DummyData

@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    destinasiId: Int?
) {
    val newDestiList = DummyData.ListDestinasi.filter { desti ->
        desti.id == destinasiId
    }
    Column(
        modifier = modifier
    ) {
        DetailContent(
            onBackClick = { navController.navigateUp() },
            destinasiList = newDestiList
        )
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DetailContent(
    destinasiList: List<Destinasi>,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // State for controlling which section is visible
    var isVisible1 by remember { mutableStateOf(true) }
    var isVisible2 by remember { mutableStateOf(false) }
    var isVisible3 by remember { mutableStateOf(false) }
    var buttonColor1 by remember { mutableStateOf(Color.Transparent) }
    var textColor1 by remember { mutableStateOf(Color.White) }
    var buttonColor2 by remember { mutableStateOf(Color.Transparent) }
    var textColor2 by remember { mutableStateOf(Color.White) }
    var buttonColor3 by remember { mutableStateOf(Color.Transparent) }
    var textColor3 by remember { mutableStateOf(Color.White) }
    var radius by remember { mutableStateOf(20.dp) }
    var isFavorite by remember { mutableStateOf(false) }

    // State for fullscreen map
    var isFullScreenMap by remember { mutableStateOf(false) }

    // State for selected photo
    var selectedPhoto by remember { mutableStateOf(destinasiList[0].photos[0]) }

    Scaffold(
        topBar = {
            if (!isFullScreenMap) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .offset(x = 10.dp, y = 10.dp)
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                            contentDescription = "Arrow Back",
                            tint = Color.White
                        )
                    }
                    Text(
                        text = "Detail",
                        style = TextStyle(
                            fontSize = 22.sp,
                            fontWeight = FontWeight(500),
                            color = Color.White
                        )
                    )
                }
            }
        }
    ) {
        if (!isFullScreenMap) {
            Column(
                modifier = modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxSize()
            ) {
                Box {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(selectedPhoto)
                            .build(),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(460.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        LazyColumn(verticalArrangement = Arrangement.Bottom,
                            modifier = Modifier
                                .width(100.dp)
                                .height(450.dp)
                                .padding(vertical = 8.dp, horizontal = 16.dp)


                        ) {
                            items(destinasiList[0].photos) { photo ->
                                AsyncImage(
                                    model = ImageRequest.Builder(LocalContext.current)
                                        .data(photo)
                                        .build(),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(80.dp)
                                        .padding(horizontal = 4.dp, vertical = 4.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable {
                                            selectedPhoto = photo
                                        }
                                )
                            }
                        }
                    }
                }
                Card(
                    modifier = modifier.fillMaxSize(),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF056D8A)
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier.padding(horizontal = 20.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .fillMaxWidth()
                                .offset(y = 20.dp)
                        ) {
                            Text(
                                text = destinasiList[0].name,
                                style = TextStyle(
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight(500),
                                    color = Color.White
                                ),
                                maxLines = 7
                            )
                            IconToggleButton(
                                checked = isFavorite,
                                onCheckedChange = {
                                    isFavorite = !isFavorite
                                }
                            ) {
                                Icon(
                                    tint = if (isFavorite) Color.Red else Color.White,
                                    modifier = modifier
                                        .size(30.dp)
                                        .graphicsLayer {
                                            scaleX = 1.3f
                                            scaleY = 1.3f
                                        },
                                    imageVector = if (isFavorite) {
                                        Icons.Filled.Favorite
                                    } else {
                                        Icons.Default.FavoriteBorder
                                    },
                                    contentDescription = null
                                )
                            }
                        }
                        Text(
                            text = destinasiList[0].lokasi,
                            style = TextStyle(
                                textAlign = TextAlign.Start,
                                fontSize = 12.sp,
                                fontWeight = FontWeight(400),
                                color = Color.White
                            ),
                            modifier = Modifier
                                .offset(y = 15.dp)
                                .fillMaxWidth()
                                .height(25.dp),
                            maxLines = 7
                        )
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(75.dp)
                                .offset(y = 45.dp)
                                .padding(horizontal = 20.dp)
                        ) {
                            TextButton(
                                onClick = {
                                    buttonColor1 = Color.White
                                    textColor1 = Color.Black
                                    isVisible1 = true
                                    isVisible2 = false
                                    isVisible3 = false
                                    buttonColor2 = Color.Transparent
                                    textColor2 = Color.White
                                    buttonColor3 = Color.Transparent
                                    textColor3 = Color.White
                                },
                                modifier = Modifier
                                    .background(buttonColor1)
                                    .height(35.dp)
                            ) {
                                Text(text = "Detail", color = textColor1)
                            }
                            TextButton(
                                onClick = {
                                    buttonColor1 = Color.Transparent
                                    textColor1 = Color.White
                                    isVisible2 = true
                                    isVisible1 = false
                                    isVisible3 = false
                                    buttonColor2 = Color.White
                                    textColor2 = Color.Black
                                    buttonColor3 = Color.Transparent
                                    textColor3 = Color.White
                                },
                                modifier = Modifier
                                    .background(buttonColor2)
                                    .height(35.dp)
                                    .clip(RoundedCornerShape(radius))
                            ) {
                                Text(text = "Lokasi", color = textColor2)
                            }
                            TextButton(
                                onClick = {
                                    buttonColor3 = Color.White
                                    textColor3 = Color.Black
                                    isVisible3 = true
                                    isVisible1 = false
                                    isVisible2 = false
                                    buttonColor1 = Color.Transparent
                                    textColor1 = Color.White
                                    buttonColor2 = Color.Transparent
                                    textColor2 = Color.White
                                },
                                modifier = Modifier
                                    .background(buttonColor3)
                                    .height(35.dp)
                            ) {
                                Text(text = "Ulasan", color = textColor3)
                            }
                        }
                        AnimatedVisibility(
                            visible = isVisible1,
                            enter = fadeIn() + expandVertically(),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 40.dp, bottom = 100.dp)
                                .clip(RoundedCornerShape(15.dp))
                        ) {
                            Box(
                                contentAlignment = Alignment.TopStart,
                                modifier = Modifier
                                    .background(Color.White)
                                    .padding(20.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "Tentang :",
                                        style = TextStyle(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight(500),
                                            color = Color.Black
                                        )
                                    )
                                    Text(
                                        text = destinasiList[0].detail,
                                        style = TextStyle(
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight(500),
                                            color = Color.Black
                                        ),
                                        modifier = Modifier.offset(y = 15.dp)
                                    )
                                }
                            }
                        }
                        AnimatedVisibility(
                            visible = isVisible2,
                            enter = fadeIn() + expandVertically(),
                            modifier = Modifier
                                .fillMaxSize()
                                .height(500.dp)
                                .padding(top = 40.dp, bottom = 100.dp)
                                .clip(RoundedCornerShape(15.dp))
                        ) {
                            Box(
                                contentAlignment = Alignment.TopCenter,
                                modifier = Modifier
                                    .background(Color(0xFF056D8A))
                                    .fillMaxSize()
                            ) {
                                MapsScreen(
                                    modifier = Modifier.fillMaxSize(),
                                    isFullScreen = isFullScreenMap,
                                    onFullScreenToggle = { isFullScreenMap = !isFullScreenMap }
                                )
                            }
                        }
                        AnimatedVisibility(
                            visible = isVisible3,
                            enter = fadeIn() + expandVertically(),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 40.dp, bottom = 100.dp)
                                .clip(RoundedCornerShape(15.dp))
                        ) {
                            Box(
                                contentAlignment = Alignment.TopCenter,
                                modifier = Modifier.background(Color.White)
                            ) {
                                Text(
                                    text = "Ulasan",
                                    style = TextStyle(
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight(500),
                                        color = Color.Black
                                    )
                                )
                            }
                        }
                    }
                }
            }
        } else {
            MapsScreen(
                modifier = Modifier.fillMaxSize(),
                isFullScreen = isFullScreenMap,
                onFullScreenToggle = { isFullScreenMap = !isFullScreenMap }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDetailScreen() {
    DetailScreen(
        navController = NavController(LocalContext.current),
        destinasiId = DummyData.ListDestinasi[0].id
    )
}
