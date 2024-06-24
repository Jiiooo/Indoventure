package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AddBusiness
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.Bungalow
import androidx.compose.material.icons.filled.Castle
import androidx.compose.material.icons.filled.ChangeHistory
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FoodBank
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.data.model.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.data.model.Budaya
import com.indoventure.indoventure.ui.theme.poppinsFontFamily
import com.indoventure.indoventure.views.components.BerandaItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Beranda(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Budaya> = DummyData.ListBudaya,
) {
    val showMenu = remember { mutableStateOf(false) }
    var isVisible1 by remember {
        mutableStateOf(false)
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row{
                    Text(
                        text = "Indo",
                        style = TextStyle(
                            fontFamily = poppinsFontFamily,
                            fontSize = 26.sp,
                            fontWeight = FontWeight(600),
                            color = Color(0xFF0A385C)
                        )
                    )
                    Text(
                        text = "venture",
                        style = TextStyle(
                            fontFamily = poppinsFontFamily,
                            fontSize = 26.sp,
                            fontWeight = FontWeight(600),
                            color = Color(0xFF41D0FE)
                        )
                    )
                }
                        },
                actions = {
                    IconButton(onClick = {showMenu.value = true}) {
                        Icon(imageVector = Icons.Default.FilterList, contentDescription = "Menu")
                    }
                    DropdownMenu(
                        expanded = showMenu.value,
                        onDismissRequest = { showMenu.value = false }) {
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Bungalow,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Situs Budaya") },
                            onClick = { navController.navigate(Screen.Budaya.route) }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.ChangeHistory,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Cagar Alam") },
                            onClick = { navController.navigate(Screen.Alam.route) }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.BeachAccess,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Pantai") },
                            onClick = { navController.navigate(Screen.Pantai.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.AccountBalance,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Wisata Religi") },
                            onClick = { navController.navigate(Screen.Religi.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.AddBusiness,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Pusat Perbelanjaan") },
                            onClick = { navController.navigate(Screen.Mall.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.FoodBank,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Wisata Kuliner") },
                            onClick = { navController.navigate(Screen.Restoran.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.SportsGymnastics,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Tempat Olahraga") },
                            onClick = { navController.navigate(Screen.Gym.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Castle,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Taman Hiburan") },
                            onClick = { navController.navigate(Screen.THiburan.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Apartment,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Penginapan") },
                            onClick = { navController.navigate(Screen.Hotel.route) },
                        )
                    }
                }
            )
        },
        floatingActionButton = {
                IconButton(
                    onClick = {isVisible1 = !isVisible1},
                    modifier = Modifier.size(50.dp)
                        .background(Color(0xFF146CB3))
                        .clip(RoundedCornerShape(45.dp))
                        .padding(5.dp),
                ) {
                    Image(painter = painterResource(id = R.drawable.chatbot), contentDescription = "Chatbot", modifier = Modifier.size(50.dp))
                }
        },
        modifier = modifier
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.padding(it)
        ) {
            items(desti, key = { it.id }){
                BerandaItem(budaya = it, modifier = Modifier.padding(horizontal = 16.dp)) { id ->
                navController.navigate(Screen.Detail1.route + "/$id")
                }
            }
        }
        AnimatedVisibility(
            visible = isVisible1,
            modifier = Modifier
                .offset(x = 50.dp,y = 120.dp)
        ) {
            test()
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun test(){
//    var url by remember { mutableStateOf("file:///android_asset/chat.html") }
//
//    AndroidView(
//        factory = {
//            WebView(it).apply {
//                layoutParams = ViewGroup.LayoutParams(
//                    ViewGroup.LayoutParams.MATCH_PARENT,
//                    ViewGroup.LayoutParams.MATCH_PARENT
//                )
//                webViewClient = WebViewClient()
//                settings.javaScriptEnabled = true
//                loadUrl(url)
//            }
//        },
//        update = {
//            it.loadUrl(url)
//        },
//        modifier = Modifier
//    )

    var url by remember { mutableStateOf("file:///android_asset/chat.html") }
    var webView by remember { mutableStateOf<WebView?>(null)
    }

    AndroidView(
        modifier = Modifier
            .width(300.dp)
            .height(500.dp),
        factory = { context ->
            WebView(context).apply {
                webViewClient = WebViewClient()
                settings.javaScriptEnabled = true
                loadUrl(url)
                webView = this
            }
        })

    }
