package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.outlined.ShareLocation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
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
    var showBottomSheet by remember { mutableStateOf(true) }
    var showBottomSheet1 by remember { mutableStateOf(false) }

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
                    .height(450.dp)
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
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Arrow Back",
                        modifier = Modifier
                            .size(35.dp),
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
                    .padding(top = 370.dp),
                elevation = CardDefaults.cardElevation(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = modifier
                            .width(250.dp)
                            .padding(top = 10.dp)
                    ) {
                        Text(
                            text = "",
                            style = MaterialTheme.typography.titleSmall,
                            maxLines = 7
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                ) {
                    TextButton(onClick = { showBottomSheet = true  }) {
                        Text(text = "Detail")
                    }
                    TextButton(onClick = { showBottomSheet = true  }) {
                        Text(text = "Lokasi")
                    }
                    TextButton(onClick = { showBottomSheet = true  }) {
                        Text(text = "Ulasan")
                    }

                }
                if (showBottomSheet) {
                    ModalBottomSheet(
                        onDismissRequest = { showBottomSheet = false },
                        modifier = modifier
                            .fillMaxWidth()
                            .height(300.dp),
                    ) {
                        Text(text = "${destinasiList[0].name}")
                    }
                }
                if (showBottomSheet1) {
                    ModalBottomSheet(
                        onDismissRequest = { showBottomSheet1 = false },
                        modifier = modifier
                            .fillMaxWidth()
                            .height(500.dp),
                    ) {
                        Text(text = "${destinasiList[0].id}")
                    }
                }
            }
        }
    }