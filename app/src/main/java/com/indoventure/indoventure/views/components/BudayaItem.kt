package com.indoventure.indoventure.views.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme

@Composable
fun BudayaItem(
    destinasi: Destinasi,
    modifier: Modifier = Modifier,
    onItemClicked: (Int) -> Unit
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Card(
                modifier = modifier
                    .width(180.dp)
                    .height(180.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
            ) {
                Card(
                    modifier = modifier
                        .width(180.dp)
                        .height(160.dp)
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = destinasi.photos[0]),
                            contentDescription = "First view",
                            contentScale = ContentScale.Crop,
                            modifier = modifier
                                .size(180.dp, 110.dp)
                        )
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = modifier
                                .width(160.dp)
                        ) {
                            Text(
                                text = destinasi.kategori,
                                color = MaterialTheme.colorScheme.primary,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.width(80.dp),
                                maxLines = 1
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(160.dp)
//                                .padding(start = 10.dp)
                        ) {
                            Text(
                                text = destinasi.name,
                                textAlign = TextAlign.Center,
                                maxLines = 7
                            )
                            IconButton(onClick = {  }) {
                                    Icon(imageVector = Icons.Outlined.BookmarkBorder,
                                        contentDescription = "BookMark",
                                        modifier = Modifier
                                            .size(60.dp)
                                    )
                            }
                        }
                    }
                }
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = modifier
                        .width(160.dp)
                        .clickable { onItemClicked(destinasi.id) }
                ) {
                        Text(
                            "Selengkapnya",
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .size(80.dp, 25.dp)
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
                }
            }
        }

//    @Preview(showBackground = true)
//    @Composable
//    private fun RekomendasiPrev() {
//        IndoventureAppTheme{
//            BudayaItem( destinasi = Destinasi(1, "Candi Borobudur","", "Budaya", "", R.drawable.a3),
//                onItemClicked = { id ->
//                    println("Destinasi : $id")
//                })
//        }
//
//    }