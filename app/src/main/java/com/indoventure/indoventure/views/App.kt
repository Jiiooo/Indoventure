package com.indoventure.indoventure.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.BrowseGallery
import androidx.compose.material.icons.filled.HeartBroken
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Topic
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AddLocation
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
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


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                        Text(text = "Indoventure")
                },
                actions = {
//                    IconButton(onClick = { shareItem(context) }) {
//                        Icon(
//                            imageVector = Icons.Default.Share, contentDescription = stringResource(
//                                id = R.string.menu_share
//                            )
//                        )
//                    }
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
                FirstScreen()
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
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        val navigationItems = listOf(
            NavigationItem(
                title = stringResource(id = R.string.menu_beranda),
                icon = Icons.Outlined.Home,
                screen = Screen.Beranda
            ),
            NavigationItem(
                title = stringResource(id = R.string.menu_suka),
                icon = Icons.Default.HeartBroken,
                screen = Screen.Suka
            ),
            NavigationItem(
                title = stringResource(id = R.string.menu_tambah),
                icon = Icons.Outlined.AddLocation,
                screen = Screen.Tambah
            ),
            NavigationItem(
                title = stringResource(id = R.string.disimpan),
                icon = Icons.Filled.BookmarkBorder,
                screen = Screen.Akun
            ),
            NavigationItem(
                title = stringResource(id = R.string.akun),
                icon = Icons.Outlined.AccountCircle,
                screen = Screen.Disimpan
            ),
        )
        navigationItems.map { item ->
            NavigationBarItem(
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                },
                icon = { Icon(imageVector = item.icon, contentDescription = item.title) },
                label = { Text(text = item.title) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPrev() {
    App()
}