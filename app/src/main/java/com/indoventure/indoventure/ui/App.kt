package com.indoventure.indoventure.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.indoventure.indoventure.data.Category
import com.indoventure.indoventure.data.DestinationData
import com.indoventure.indoventure.navigation.BottomBar
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.navigation.switchTab
import com.indoventure.indoventure.navigation.tabRoutes
import com.indoventure.indoventure.ui.screens.*

@Composable
fun App() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val back: () -> Unit = { navController.popBackStack() }
    val openDetail: (Int) -> Unit = { navController.navigate(Screen.Detail.routeFor(it)) }
    val enterApp: () -> Unit = {
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Welcome.route) { inclusive = true }
        }
    }

    Scaffold(
        bottomBar = {
            if (currentRoute in tabRoutes) BottomBar(navController, currentRoute)
        },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        // Inset atas ditangani tiap layar, jadi hanya sisakan ruang untuk bar bawah.
        val bottom = PaddingValues(bottom = padding.calculateBottomPadding())
        NavHost(
            navController = navController,
            startDestination = Screen.Welcome.route,
            modifier = Modifier
                .padding(bottom)
                .consumeWindowInsets(bottom),
        ) {
            composable(Screen.Welcome.route) {
                WelcomeScreen(
                    onLogin = { navController.navigate(Screen.Login.route) },
                    onGuest = enterApp,
                )
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    onBack = back,
                    onLogin = enterApp,
                    onSignUp = { navController.navigate(Screen.SignUp.route) },
                )
            }
            composable(Screen.SignUp.route) {
                SignUpScreen(onBack = back, onDone = back)
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    onDestination = openDetail,
                    onCategory = { navController.navigate(Screen.CategoryList.routeFor(it)) },
                    onChat = { navController.navigate(Screen.Chat.route) },
                )
            }
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    onDestination = openDetail,
                    onExplore = { navController.switchTab(Screen.Home) },
                )
            }
            composable(Screen.Add.route) {
                AddDestinationScreen(onCancel = { navController.switchTab(Screen.Home) })
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onEditProfile = { navController.navigate(Screen.EditProfile.route) },
                    onLogout = {
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    },
                )
            }
            composable(Screen.EditProfile.route) { EditProfileScreen(onBack = back) }
            composable(Screen.Chat.route) { ChatScreen(onBack = back) }
            composable(Screen.CategoryList.route) { entry ->
                val name = entry.arguments?.getString("category")
                val category = Category.entries.firstOrNull { it.name == name } ?: Category.CULTURE
                CategoryScreen(category, onBack = back, onDestination = openDetail)
            }
            composable(
                Screen.Detail.route,
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
            ) { entry ->
                DetailScreen(DestinationData.byId(entry.arguments?.getInt("id")), onBack = back)
            }
        }
    }
}
