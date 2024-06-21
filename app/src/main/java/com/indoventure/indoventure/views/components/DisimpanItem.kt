package com.indoventure.indoventure.views.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme

@Composable
fun DisimpanItem(
    destinasi: Destinasi,
    modifier: Modifier = Modifier,
    onItemClicked: (Int) -> Unit
){
    Card(
        modifier = modifier
            .size(200.dp)
            .padding(10.dp)
            .clickable { onItemClicked(destinasi.id) },
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
            Row(
                modifier.clip(RoundedCornerShape(15.dp, 15.dp))
            ) {
                Image(
                    painter = painterResource(id = destinasi.photos[0]),
                    contentDescription = "First view",
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                        .size(78.dp)
                        .padding(1.dp)
                )
                Image(
                    painter = painterResource(id = destinasi.photos[0]),
                    contentDescription = "First view",
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                        .size(78.dp)
                        .padding(1.dp)
                )
            }
            Row {
                Image(
                    painter = painterResource(id = destinasi.photos[0]),
                    contentDescription = "First view",
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                            .size(78.dp)
                        .padding(1.dp)
                )
                Image(
                    painter = painterResource(id = destinasi.photos[0]),
                    contentDescription = "First view",
                    contentScale = ContentScale.Crop,
                    modifier = modifier
                        .size(78.dp)
                        .padding(1.dp)
                )
            }
        Text(text = "Budaya", modifier = Modifier.padding( start = 5.dp))
        }
    }

//@Preview(showBackground = true)
//@Composable
//private fun Prev() {
//    IndoventureAppTheme{
//        DisimpanItem( destinasi = Destinasi(1, "Candi Borobudur","", "Budaya", "Jogja", R.drawable.a3),
//            onItemClicked = { })
//    }
//
//}