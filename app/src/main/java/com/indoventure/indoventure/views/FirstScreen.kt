package com.indoventure.indoventure.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.indoventure.indoventure.R
import com.indoventure.indoventure.navigation.MyNavigation
import com.indoventure.indoventure.navigation.Route
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.views.screenlogin.login.LoginScreen
import com.indoventure.indoventure.views.screenlogin.signup.PolicyScreen
import com.indoventure.indoventure.views.screenlogin.signup.PricacyScreen
import com.indoventure.indoventure.views.screenlogin.signup.SignUpScreen

@Composable
fun FirstScreen(navHostController: NavHostController){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.First.route){
        composable("First"){
            First(navController = navController)
        }
        composable("Beranda"){
            Beranda(navController = navController)
        }
        composable("MyNavigation"){
            MyNavigation(navController)
        }
        navigation(startDestination = Route.LoginScreen().name, route = "login_flow") {
            composable(route = Route.LoginScreen().name) {
                LoginScreen(
                    onLoginClick = {
                        navHostController.navigate(
                            Route.HomeScreen().name
                        ) {
                            popUpTo(route = "login_flow")
                        }
                    },
                    onSignUpClick = {
                        navHostController.navigateToSingleTop(
                            Route.SignUpScreen().name
                        )
                    }
                )
            }
            composable(route = Route.SignUpScreen().name) {
                SignUpScreen(
                    onSignUpClick = {
                        navHostController.navigate(
                            Route.HomeScreen().name
                        ){
                            popUpTo("login_flow")
                        }
                    },
                    onLoginClick = {
                        navHostController.navigateToSingleTop(
                            Route.LoginScreen().name
                        )
                    },
                    onPrivacyClick = {
                        navHostController.navigate(
                            Route.PrivacyScreen().name
                        ){
                            launchSingleTop = true
                        }
                    },
                    onPolicyClick = {
                        navHostController.navigate(
                            Route.PolicyScreen().name
                        ){
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(route = Route.PolicyScreen().name) {
                PolicyScreen {
                    navHostController.navigateUp()
                }
            }
            composable(route = Route.PrivacyScreen().name) {
                PricacyScreen {
                    navHostController.navigateUp()

                }
            }
        }
        composable(Screen.App.route) {
            App()
        }
    }
}

fun NavController.navigateToSingleTop(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
@Composable
fun First(navController: NavController) {
    val modifier = Modifier
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.a3),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.indoventure_rounded),
                    contentDescription = null,
                )
                Image(
                    painter = painterResource(id = R.drawable.indoventure),
                    contentDescription = null,
                    modifier = Modifier
                        .width(180.dp)
                )
            }
            Card(
                modifier = modifier
                    .width(360.dp)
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
                        text = "Selamat datang di indoventure",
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
                        text = "Sumber Informasi Destinasi Wisata Terpencil",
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
                    Button(
                        onClick = { navController.navigate("login_flow") },
                        shape = MaterialTheme.shapes.large,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF056D8A)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Text(
                            text = "Login",
                            style = TextStyle(
                                fontSize = 22.sp,
                                fontWeight = FontWeight(500),
                                color = Color.White
                            )
                        )
                    }
                    Text(
                        text = "--Atau--",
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
                    OutlinedButton(
                        onClick = { navController.navigate("App") },
                        shape = MaterialTheme.shapes.large,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6B6A6A)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Text(
                            text = "Masuk sebagai tamu",
                            style = TextStyle(
                                fontSize = 22.sp,
                                fontWeight = FontWeight(500),
                                color = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}
