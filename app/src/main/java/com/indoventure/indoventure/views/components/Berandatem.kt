    package com.indoventure.indoventure.views.components

    import androidx.compose.foundation.Image
    import androidx.compose.foundation.clickable
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.offset
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.foundation.layout.width
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Bookmark
    import androidx.compose.material.icons.filled.Favorite
    import androidx.compose.material.icons.filled.FavoriteBorder
    import androidx.compose.material.icons.filled.Star
    import androidx.compose.material.icons.filled.StarBorder
    import androidx.compose.material.icons.outlined.BookmarkBorder
    import androidx.compose.material.icons.outlined.ShareLocation
    import androidx.compose.material.icons.outlined.StarBorder
    import androidx.compose.material3.CardDefaults
    import androidx.compose.material3.Icon
    import androidx.compose.material3.IconToggleButton
    import androidx.compose.material3.OutlinedCard
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.setValue
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.draw.clip
    import androidx.compose.ui.draw.drawWithCache
    import androidx.compose.ui.geometry.CornerRadius
    import androidx.compose.ui.graphics.Brush
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.graphics.graphicsLayer
    import androidx.compose.ui.layout.ContentScale
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.text.TextStyle
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextAlign
    import androidx.compose.ui.text.style.TextOverflow
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import com.indoventure.indoventure.R
    import com.indoventure.indoventure.data.Destinasi
    import com.indoventure.indoventure.ui.theme.IndoventureAppTheme
    import com.indoventure.indoventure.ui.theme.montserratFontFamily
    import com.indoventure.indoventure.ui.theme.poppinsFontFamily


    @Composable
    fun BerandaItem(
        destinasi: Destinasi,
        modifier: Modifier = Modifier,
        onItemClicked: (Int) -> Unit
    ) {
        var isFavorite by remember { mutableStateOf(false) }
        var isSave by remember { mutableStateOf(false) }
        var isStark by remember { mutableStateOf(false) }

        Box(
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = destinasi.photo),
                contentDescription = "First view",
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .size(400.dp, 500.dp)
                    .clip(RoundedCornerShape(15.dp))
            )
            IconToggleButton(
                checked = isFavorite,
                onCheckedChange = {
                    isFavorite = !isFavorite
                },
                modifier = modifier
                    .size(70.dp)
                    .offset(x = 130.dp, y = -215.dp)
            ) {
                Icon(
                    tint = if (isFavorite) Color.Red else Color.White,
                    modifier = modifier
                        .size(100.dp)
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
            Box(
                modifier = Modifier.offset( x = 0.dp, y = 170.dp)
            ) {
                OutlinedCard(
                    modifier = modifier
                        .width(300.dp)
                        .height(120.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = modifier
                            .width(300.dp)
                            .height(130.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .fillMaxWidth()
                                .height(40.dp)
                        ) {
                            Text(
                                text = destinasi.kategori,
                                style = TextStyle(
                                    fontSize = 18.sp,
                                    fontFamily = poppinsFontFamily,
                                    fontWeight = FontWeight(400),
                                    color = Color(0xAB0D3C6B),
                                ),
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.width(80.dp)
                                ,
                                maxLines = 1
                            )
                            IconToggleButton(
                                checked = isStark,
                                onCheckedChange = {
                                    isStark = !isStark
                                },
                                modifier = Modifier.size(60.dp)
                            ) {
                                Icon(
                                    tint = Color.Black,
                                    modifier = modifier
                                        .size(60.dp)
                                        .graphicsLayer {
                                            scaleX = 1.3f
                                            scaleY = 1.3f
                                        },
                                    imageVector = if (isStark) {
                                        Icons.Filled.Bookmark
                                    } else {
                                        Icons.Outlined.BookmarkBorder
                                    },
                                    contentDescription = null
                                )
                            }
                        }
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = destinasi.name,
                                style = TextStyle(
                                    fontSize = 18.sp,
                                    fontFamily = montserratFontFamily),
                                fontWeight = FontWeight(700),
                                color = Color(0xCC000000),
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .clickable { onItemClicked(destinasi.id) }
                                .fillMaxWidth()
                        ) {
                            Icon(
                                tint = Color.Black,
                                imageVector = Icons.Outlined.ShareLocation,
                                contentDescription = "Star"
                            )
                            Text(
                                text = destinasi.lokasi,
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontFamily = montserratFontFamily),
                                fontWeight = FontWeight(300),
                                color = Color(0xCC000000),
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.width(60.dp),
                                maxLines = 1
                            )
                            Text("Selengkapnya", textAlign = TextAlign.Center, style = TextStyle(
                                fontSize = 13.sp,
                                fontFamily = poppinsFontFamily,
                                fontWeight = FontWeight(700),
                                color = Color(0xFFFFFFFF)
                            ), modifier = Modifier
                                .size(120.dp, 20.dp)
                                .offset(x = 50.dp)
                                .clip(RoundedCornerShape(25.dp))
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
                                })
                        }
                    }
                }
                IconToggleButton(
                    checked = isSave,
                    onCheckedChange = {
                        isSave = !isSave
                    },
                    modifier = modifier
                        .size(60.dp)
                        .offset(x = 210.dp, y = 35.dp)
                ) {
                    Icon(
                        tint = Color.Black,
                        modifier = modifier
                            .size(70.dp)
                            .graphicsLayer {
                                scaleX = 1.3f
                                scaleY = 1.3f
                            },
                        imageVector = if (isSave) {
                            Icons.Filled.Star
                        } else {
                            Icons.Outlined.StarBorder
                        },
                        contentDescription = null
                    )
                }

            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    private fun BerandaItemPreview() {
        IndoventureAppTheme{
            BerandaItem(
                destinasi = Destinasi(1, "Candi Borobudur","", "Budaya", "Jogja", R.drawable.a3),
                onItemClicked = { id ->
                    println("Destinasi : $id")
                }
            )
        }
    }