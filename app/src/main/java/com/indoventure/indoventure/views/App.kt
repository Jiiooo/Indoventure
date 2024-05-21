package com.indoventure.indoventure.views

import android.annotation.SuppressLint
import android.icu.text.ListFormatter.Width
import android.text.style.MetricAffectingSpan
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AddLocation
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.Color.Companion.Yellow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.indoventure.indoventure.navigation.NavigationItem
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.Screen
import kotlinx.coroutines.launch


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val showMenu = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Indoventure") },
//                navigationIcon = {
//                    IconButton(onClick = { /*TODO*/ }) {
//                        Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
//                    }
//                },
                actions = {
                    IconButton(onClick = {showMenu.value = true}) {
                        Icon(imageVector = Icons.Default.FilterList, contentDescription = "Menu")
                    }
                    DropdownMenu(
                        expanded = showMenu.value,
                        onDismissRequest = { showMenu.value = false }) {
                        DropdownMenuItem(
                            text = { Text(text = "Gatau1") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Gatau2") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Gatau3") },
                            onClick = { /*TODO*/ }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Gatau4") },
                            onClick = { /*TODO*/ }
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomBar(navController)
        },
        modifier = modifier
    ) { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Beranda.route,
            modifier = modifier.padding(contentPadding)
        ) {
            composable(Screen.Beranda.route) {
                Beranda(navController)
            }
            composable(Screen.Suka.route) {
                Budaya(navController)
            }
            composable(Screen.Tambah.route) {
                FirstScreen()
            }
            composable(Screen.Disimpan.route) {
                FirstScreen()
            }
            composable(Screen.Akun.route) {
                FirstScreen()
            }

            composable(
                Screen.Detail.route + "/{destinasiId}",
                arguments = listOf(navArgument("destinasiId") { type = NavType.IntType })
            ) { navBackStackEntry ->
                DetailScreen(
                    navController = navController,
                    destinasiId = navBackStackEntry.arguments?.getInt("destinasiId")
                )
            }
        }
    }
}

@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier,

) {
    NavigationBar(
  modifier = modifier, containerColor = NavigationBarDefaults.containerColor, contentColor = Color(0xFF0D3C6B)
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route




        val navigationItems = listOf(
            NavigationItem(
                title = stringResource(id = R.string.menu_beranda),
                icon = Icons.Outlined.Home,
                screen = Screen.Beranda,

            ),
            NavigationItem(
                title = stringResource(id = R.string.menu_suka),
                icon = Icons.Outlined.Favorite,
                screen = Screen.Suka,

            ),
            NavigationItem(
                title = stringResource(id = R.string.menu_tambah),
                icon = Icons.Outlined.AddLocation,
                screen = Screen.Tambah,

            ),
            NavigationItem(
                title = stringResource(id = R.string.disimpan),
                icon = Icons.Filled.BookmarkBorder,
                screen = Screen.Akun,

            ),
            NavigationItem(
                title = stringResource(id = R.string.akun),
                icon = Icons.Outlined.AccountCircle ,
                screen = Screen.Disimpan,
            ),
        )
        navigationItems.map { item ->
            NavigationBarItem(selected = currentRoute == item.screen.route, onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                }, icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        modifier = Modifier
                            .border(
                                border = BorderStroke(width = 2.dp, Color(0xFF1064EA)),
                                shape = RoundedCornerShape(100.dp)
                            )
                            .padding(5.dp)
                    )
                }, label = { Text(text = item.title) })
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun AppPrev() {
    App()
}