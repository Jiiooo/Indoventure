package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.indoventure.indoventure.R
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
            destinasiList = newDestiList)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun DetailContent(
    destinasiList: List<Destinasi>,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Detail"
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Arrow Back"
                        )
                    }
                }
            )
        }
    ) {
        Box(
            modifier = modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(data = destinasiList[0].photo)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier
            ) {
                Card(
                    modifier = modifier
                        .fillMaxWidth()
                        .height(540.dp)
                        .padding(top = 180.dp)
                        .clip(RoundedCornerShape(40.dp)),
                    elevation = CardDefaults.cardElevation(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                )
                {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "-----",
                            style = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 25.sp,
                                fontWeight = FontWeight(900),
                                color = Color.Black
                            ),
                            modifier = Modifier
                                .width(250.dp),
                            maxLines = 2
                        )
                        Text(
                            text = "${destinasiList[0].name}",
                            style = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 32.sp,
                                fontWeight = FontWeight(900),
                                color = Color(0xFF0D3C6B)
                            ),
                            modifier = Modifier
                                .width(250.dp)
                                .padding(0.dp, 5.dp),
                            maxLines = 2
                        )
                        Text(
                            text = "${destinasiList[0].lokasi}",
                            style = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 15.sp,
                                fontWeight = FontWeight(300),
                                color = Color(0xFF496989)
                            ),
                            modifier = Modifier
                                .width(250.dp)
                                .padding(0.dp, 10.dp),
                            maxLines = 7
                        )
                        Text(
                            text = "${destinasiList[0].kategori}",
                            style = TextStyle(
                                textAlign = TextAlign.Center,
                                fontSize = 25.sp,
                                fontWeight = FontWeight(900),
                                color = Color(0xFF606060)
                            ),
                            modifier = Modifier
                                .width(250.dp)
                                .padding(0.dp, 5.dp),
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}