package com.indoventure.indoventure.views.components

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ShareLocation
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme

@Composable
fun HomeItem(
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier
    ) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
        ) {
        Image(
            painter = painterResource(id = R.drawable.firstview),
            contentDescription = "First view",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(400.dp, 500.dp)
                .clip(RoundedCornerShape(15.dp))
        )
            Box(
                modifier = Modifier.offset( x = 0.dp, y = 160.dp)
            ) {
            Card(
                modifier = modifier
                    .width(300.dp)
                    .height(140.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Box (
                    contentAlignment = Alignment.Center,
                    modifier = modifier.fillMaxSize()
                ) {
                    Column {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(250.dp)
                                .padding(top = 10.dp)
                        ) {
                            Text(
                                text = "Lorem",
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 7
                            )
                            IconButton(onClick = { /*TODO*/ }) {
                                Icon(
                                    imageVector = Icons.Outlined.BookmarkBorder,
                                    contentDescription = "Star",
                                    modifier = Modifier
                                        .size(60.dp)
                                )
                            }
                        }
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(250.dp)
                        ) {
                            Text(
                                text = "Lorem",
                                textAlign = TextAlign.Center,
                                maxLines = 7
                            )
                            Icon(
                                imageVector = Icons.Default.StarBorder,
                                contentDescription = "Star"
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = modifier
                                .width(250.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ShareLocation,
                                contentDescription = "Star"
                            )
                            Text(
                                text = "Lorem",
                                maxLines = 7
                            )
                            TextButton(
                                onClick = {
                                    if (onClick != null) {
                                        onClick(  /*TODO*/)
                                    }
                                },
                                modifier = modifier
                            ) {
                                Text(
                                    "Hello Compose!",
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .size(120.dp, 20.dp)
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

            }
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    private fun HomeItemPrev() {
        IndoventureAppTheme{
            HomeItem( onClick = null )
        }

    }