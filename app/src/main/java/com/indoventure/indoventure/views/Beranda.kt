package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.data.Destinasi
import com.indoventure.indoventure.data.DummyData
import com.indoventure.indoventure.ui.theme.poppinsFontFamily
import com.indoventure.indoventure.views.components.BerandaItem


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Beranda(
    navController: NavController,
    modifier: Modifier = Modifier,
    desti: List<Destinasi> = DummyData.ListDestinasi,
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
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Situs Budaya") },
                            onClick = { navController.navigate(Screen.Budaya.route) },
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Cagar Alam") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Pantai") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Home,
                                    contentDescription = ""
                                )
                            },
                            text = { Text(text = "Wisata Religi") },
                            onClick = {  }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            IconButton(onClick = {isVisible1 = !isVisible1},
                modifier = Modifier
                    .background(Color.Black)
                    .clip(RoundedCornerShape(20.dp))) {
                Icon(
                    imageVector = Icons.Default.Android,
                    contentDescription = "Arrow Back",
                    modifier = Modifier
                        .size(70.dp),
                    Color.White
                )
            }
        },
        modifier = modifier
    ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier.padding(it)
        ) {
            items(desti, key = { it.id }){
                BerandaItem(destinasi = it, modifier = Modifier.padding(horizontal = 16.dp)) { id ->
                    navController.navigate(Screen.Detail.route + "/$id")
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