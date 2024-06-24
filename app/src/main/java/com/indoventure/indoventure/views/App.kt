package com.indoventure.indoventure.views

import AddDestinationScreen
import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navOptions
import com.indoventure.indoventure.views.components.BottomBar
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.navigation.shouldShowBottomBar
import com.indoventure.indoventure.views.componentslogin.login.LoginScreen
import com.indoventure.indoventure.views.componentslogin.signup.SignUpScreen


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun App(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val navBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStack?.destination?.route

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
            visible = currentRoute.shouldShowBottomBar()
        ) {
            BottomBar(navController)
        }
        },
        modifier = modifier
    ) { contentPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.First.route,
            modifier = modifier.padding(contentPadding)
        ) {
            composable(Screen.First.route) {
                First(navController = navController)
            }
            composable(Screen.LoginScreen.route) {
                LoginScreen(
                    onLoginClick = {navController.navigate(Screen.App.route)},
                    onSignUpClick = {navController.navigate(Screen.SignUpScreen.route)}
                )
            }
            composable(Screen.App.route) {
                App()
            }
            composable(Screen.Beranda.route) {
                Beranda(navController)
            }
            composable(Screen.Suka.route) {
                Favorite(navController)
            }
            composable(Screen.Tambah.route) {
                AddDestinationScreen(navController)
            }
            composable(Screen.Disimpan.route) {
                Disimpan(navController)
            }
            composable(Screen.DetailDisimpan.route) {
                DetailDisimpan(navController)
            }
            composable(Screen.Akun.route) {
                ProfileScreen(navController)
            }
            composable(Screen.Budaya.route) {
                Budaya(navController)
            }
            composable(Screen.Alam.route) {
                Alam(navController)
            }
            composable(Screen.Religi.route) {
                Religi(navController)
            }
            composable(Screen.Pantai.route) {
                Pantai(navController)
            }
            composable(Screen.THiburan.route) {
                THiburan(navController)
            }
            composable(Screen.Gym.route) {
                Gym(navController)
            }
            composable(Screen.Hotel.route) {
                Hotel(navController)
            }
            composable(Screen.Restoran.route) {
                Kuliner(navController)
            }
            composable(Screen.Mall.route) {
                Mall(navController)
            }
            composable(Screen.SignUpScreen.route) {
                SignUpScreen(
                    onSignUpClick = { navController.navigate(Screen.LoginScreen.route) },
                    onLoginClick = { navController.navigate(Screen.Beranda.route) },
                    onPolicyClick = { /*TODO*/ }){}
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
            composable(
                Screen.Detail1.route + "/{BudayaId}",
                arguments = listOf(navArgument("BudayaId") { type = NavType.IntType })
            ) { navBackStackEntry ->
                DetailScreen1(
                    navController = navController,
                    BudayaId = navBackStackEntry.arguments?.getInt("BudayaId")
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPrev() {
    App()
}