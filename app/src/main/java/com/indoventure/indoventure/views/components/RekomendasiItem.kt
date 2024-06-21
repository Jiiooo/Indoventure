package com.indoventure.indoventure.views.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.ShareLocation
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RekomendasiItem(
    destinasi: Destinasi,
    modifier: Modifier = Modifier,
    onItemClicked: (Int) -> Unit
    ) {
    Card(
        modifier = modifier
                    .width(320.dp)
                    .height(250.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
            Image(
                painter = painterResource(id = destinasi.photos[0]),
                contentDescription = "First view",
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .size(320.dp, 180.dp)
                    .clip(RoundedCornerShape(15.dp, 15.dp, 0.dp, 0.dp))
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = modifier
                    .width(250.dp)
                    .padding(top = 10.dp)
            ) {
                Text(
                    text = destinasi.kategori,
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
                    text = destinasi.name,
                    textAlign = TextAlign.Center,
                    maxLines = 7
                )
                    Text(
                        "Selengkapnya",
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .clickable { onItemClicked(destinasi.id)}
                            .size(150.dp, 25.dp)
                            .offset( x = 20.dp)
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
                    text = destinasi.lokasi,
                    maxLines = 7
                )
                }

            }
        }
}

//@Preview(showBackground = true)
//@Composable
//private fun RekomendasiPrev() {
//    IndoventureAppTheme{
//        RekomendasiItem( destinasi = Destinasi(1, "Candi Borobudur","", "Budaya", "Jogja", R.drawable.a3),
//            onItemClicked = { id ->
//                println("Destinasi : $id")
//            })
//    }
//
//}
