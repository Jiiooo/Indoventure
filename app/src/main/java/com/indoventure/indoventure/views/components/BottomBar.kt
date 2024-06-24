package com.indoventure.indoventure.views.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AddLocation
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.NavigationItem
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.ui.theme.timesnewFontFamily
import com.indoventure.indoventure.views.App

@Composable
fun BottomBar(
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
//            NavigationItem(
//                title = stringResource(id = R.string.disimpan),
//                icon = Icons.Filled.BookmarkBorder,
//                screen = Screen.Disimpan,
//
//                ),
            NavigationItem(
                title = stringResource(id = R.string.akun),
                icon = Icons.Outlined.AccountCircle ,
                screen = Screen.Akun,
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
                icon = {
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
                },
                label = {
                    Text(
                        text = item.title,
                        style = TextStyle(
                            fontFamily = timesnewFontFamily,
                            fontWeight = FontWeight(400),
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPrev() {
    App()
}