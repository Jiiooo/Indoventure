package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.google.accompanist.pager.ExperimentalPagerApi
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
            onBackClick = {navController.navigateUp()},
            destinasiList = newDestiList
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPagerApi::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DetailContent(
    destinasiList: List<Destinasi>,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isVisible1 by remember {
        mutableStateOf(true)
    }
    var isVisible2 by remember {
        mutableStateOf(false)
    }
    var isVisible3 by remember {
        mutableStateOf(false)
    }
    var buttonColor1 by remember {
        mutableStateOf(Color.Transparent)
    }
    var textColor1 by remember {
        mutableStateOf(Color.White)
    }
    var buttonColor2 by remember {
        mutableStateOf(Color.Transparent)
    }
    var textColor2 by remember {
        mutableStateOf(Color.White)
    }
    var buttonColor3 by remember {
        mutableStateOf(Color.Transparent)
    }
    var textColor3 by remember {
        mutableStateOf(Color.White)
    }
    var radius by remember {
        mutableStateOf(20.dp)
    }
    var isFavorite by remember { mutableStateOf(false) }
        Box(
            modifier = modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(data = destinasiList[0].photo)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(460.dp)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .width(500.dp)
                    .height(100.dp)
                    .padding(20.dp)
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = "Arrow Back",
                        modifier = Modifier
                            .size(35.dp),
                        Color.White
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
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .offset(y = 450.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF056D8A)
                )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = modifier.padding( horizontal = 20.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    modifier = modifier
                        .fillMaxWidth()
                        .offset(y = 20.dp)
                ) {
                    Text(
                        text = "${destinasiList[0].name}",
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
                                tint = Color.White,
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
                        text = "${destinasiList[0].lokasi}",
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
                    ){
                        TextButton(
                            onClick =
                            {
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
                            Text(text = "Detail",color = textColor1)
                        }
                        TextButton(onClick = {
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
                            Text(text = "Lokasi",color = textColor2)
                        }
                        TextButton(onClick = {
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
                            Text(text = "Ulasan",color = textColor3)
                        }
                    }
                    AnimatedVisibility(
                        visible = isVisible1,
                        enter = fadeIn() + expandVertically(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .clip(RoundedCornerShape(15.dp))
                    ) {
                        Box(
                           contentAlignment = Alignment.TopStart,
                            modifier = Modifier
                                .background(Color.White)
                                .padding(20.dp)
                        ){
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
                                    text = "${destinasiList[0].detail}",
                                    style = TextStyle(
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight(500),
                                        color = Color.Black
                                    ),
                                    modifier = Modifier.offset( y = 15.dp)
                                )
                            }
                        }
                    }
                    AnimatedVisibility(
                        visible = isVisible2,
                        enter = fadeIn() + expandVertically(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .clip(RoundedCornerShape(15.dp))) {
                        Box(
                            contentAlignment = Alignment.TopCenter,
                            modifier = Modifier.background(Color.White)
                        ) {
                            Text(
                                text = "Lokasi",
                                style = TextStyle(
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight(500),
                                    color = Color.Black
                                )
                            )
                        }
                    }
                    AnimatedVisibility(
                        visible = isVisible3,
                        enter = fadeIn() + expandVertically(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .clip(RoundedCornerShape(15.dp))) {
                        Box(
                            contentAlignment = Alignment.TopCenter,
                            modifier = Modifier.background(Color.White)
                        ){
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
}