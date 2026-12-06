package com.indoventure.indoventure.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AddLocation
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.indoventure.indoventure.R

private data class Tab(val screen: Screen, @StringRes val label: Int, val icon: ImageVector)

private val tabs = listOf(
    Tab(Screen.Home, R.string.menu_beranda, Icons.Outlined.Home),
    Tab(Screen.Favorites, R.string.menu_suka, Icons.Outlined.FavoriteBorder),
    Tab(Screen.Add, R.string.menu_tambah, Icons.Outlined.AddLocation),
    Tab(Screen.Profile, R.string.menu_akun, Icons.Outlined.AccountCircle),
)

val tabRoutes = tabs.map { it.screen.route }

/** Pindah antar tab tanpa menumpuk layar yang sama di back stack. */
fun NavController.switchTab(screen: Screen) {
    navigate(screen.route) {
        popUpTo(Screen.Home.route) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun BottomBar(navController: NavController, currentRoute: String?) {
    NavigationBar {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = currentRoute == tab.screen.route,
                onClick = { navController.switchTab(tab.screen) },
                icon = { Icon(tab.icon, contentDescription = null) },
                label = { Text(stringResource(tab.label)) },
            )
        }
    }
}
