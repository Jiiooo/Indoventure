package com.indoventure.indoventure.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.indoventure.indoventure.views.componentslogin.route.Route
import com.indoventure.indoventure.navigation.Screen
import com.indoventure.indoventure.ui.theme.poppinsFontFamily
import com.indoventure.indoventure.views.componentslogin.login.LoginScreen
import com.indoventure.indoventure.views.componentslogin.signup.PolicyScreen
import com.indoventure.indoventure.views.componentslogin.signup.PricacyScreen
import com.indoventure.indoventure.views.componentslogin.signup.SignUpScreen

@Composable
fun FirstScreen(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.First.route){
        composable("First"){
            First(navController = navController)
        }
        composable("Login"){
           LoginScreen(onLoginClick = { navController.navigate(Screen.App.route) }) {}
        }
        composable("App") {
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
                Row {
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
                    Spacer(modifier = Modifier.height(30.dp))
                    Text(
                        text = "Selamat Datang di Indoventure",
                        style = TextStyle(
                            fontFamily = poppinsFontFamily,
                            textAlign = TextAlign.Center,
                            fontSize = 27.sp,
                            fontWeight = FontWeight(700),
                            color = Color(0xFF0D3C6B)
                        ),
                        modifier = Modifier
                            .width(232.dp)
                            .height(78.dp),
                        maxLines = 2
                    )
                    Text(
                        text = "Sumber Informasi Destinasi Wisata Terpencil",
                        style = TextStyle(
                            textAlign = TextAlign.Center,
                            fontSize =10.sp,
                            fontWeight = FontWeight(400),
                            color = Color(0xFF496989)
                        ),
                        modifier = Modifier
                            .width(232.dp)
                            .height(25.dp),
                        maxLines = 7
                    )
                    Button(
                        onClick = { navController.navigate("Login") },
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
                                fontSize = 20.sp,
                                lineHeight = 15.4.sp,
                                fontFamily = poppinsFontFamily,
                                fontWeight = FontWeight(700),
                                color = Color(0xFFFFFFFF),
                                letterSpacing = 0.2.sp,
                            ),
                        )
                    }
                    Spacer(modifier = Modifier.height(11.dp))
                    Text(
                        text = "Atau",
                        style = TextStyle(
                            fontSize = 18.sp,
                            lineHeight = 20.sp,
                            fontFamily = poppinsFontFamily,
                            fontWeight = FontWeight(700),
                            color = Color(0xFF606060),
                            textAlign = TextAlign.Center,
                            letterSpacing = 0.4.sp
                        ),
                    )
                    Spacer(modifier = Modifier.height(11.dp))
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
                            text = "Masuk sebagai tamu ",
                            style = TextStyle(
                                fontSize = 20.sp,
                                lineHeight = 15.4.sp,
                                fontFamily = poppinsFontFamily,
                                fontWeight = FontWeight(700),
                                color = Color(0xFFFFFFFF),
                                letterSpacing = 0.2.sp,
                            )
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FirstScreenPrev() {
    FirstScreen()
}