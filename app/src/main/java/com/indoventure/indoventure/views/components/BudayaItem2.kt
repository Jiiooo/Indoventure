package com.indoventure.indoventure.views.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.indoventure.indoventure.data.model.Budaya
import com.indoventure.indoventure.data.model.Destinasi

@Composable
fun BudayaItem2(
    budaya: Budaya,
    modifier: Modifier = Modifier,
    onItemClicked: (Int) -> Unit
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Card(
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
            ) {

                    Column {
                        Image(
                            painter = painterResource(id = budaya.photos[0]),
                            contentDescription = "First view",
                            contentScale = ContentScale.Crop,
                            modifier = modifier
                                .size(180.dp, 110.dp)
                        )
                        Row(
                            horizontalArrangement = Arrangement.Center,

                        ) {
                            Text(
                                text = budaya.kategori,
                                color = MaterialTheme.colorScheme.primary,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.Start,

                        ) {
                            Text(
                                text = budaya.name,
                                textAlign = TextAlign.Start,
                                maxLines = 7
                            )
//                            IconButton(onClick = {  }) {
//                                    Icon(imageVector = Icons.Outlined.BookmarkBorder,
//                                        contentDescription = "BookMark",
//                                        modifier = Modifier
//                                            .size(60.dp)
//                                    )
//                            }
                        }
                        Spacer(modifier = Modifier.height(20.dp))
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = modifier
                                .width(180.dp)
                                .clickable { onItemClicked(budaya.id) }
                        ) {
                            Text(
                                "Selengkapnya",
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .width(130.dp)
                                    .size(25.dp,)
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
                        }}
                }

                }
            }


@Preview
@Composable
fun PreviewBudayaItem2() {
    val dummyBudaya = Budaya(
        id = 1,
        name = "Candi Prambanan",
        kategori = "Tarian Tradisional",
        detail = "",
        lokasi = "Kec. Prambanan",
        photos = listOf(R.drawable.prambanan1, R.drawable.prambanan2, R.drawable.prambanan3)
    )
    BudayaItem2(budaya = dummyBudaya, onItemClicked = {})
}