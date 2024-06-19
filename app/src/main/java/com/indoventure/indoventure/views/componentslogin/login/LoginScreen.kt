package com.indoventure.indoventure.views.componentslogin.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme
import com.indoventure.indoventure.views.componentslogin.components.HeaderText
import com.indoventure.indoventure.views.componentslogin.components.LoginTextField
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.indoventure.indoventure.ui.theme.interFontFamily
import com.indoventure.indoventure.ui.theme.poppinsFontFamily

val defaultPadding = 16.dp
@Composable
fun LoginScreen(onLoginClick: () -> Unit, onSignUpClick: () -> Unit) {
    val (userName, setUsername) = rememberSaveable { mutableStateOf("") }
    val (password, setPassword) = rememberSaveable { mutableStateOf("") }
    val (checked, onCheckedChange) = rememberSaveable { mutableStateOf(false) }
    val isFieldsEmpty = userName.isNotEmpty() && password.isNotEmpty()
    val context = LocalContext.current
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        HeaderText(
            text = "Login",

            modifier = Modifier
                .padding(vertical = 40.dp)
                .align(alignment = Alignment.Start)
        )

        LoginTextField(
            value = userName,
            onValueChange = setUsername,
            labelText = "Nama / Email",
            leadingIcon = Icons.Default.Person,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            shape = RoundedCornerShape(30),
            value = password,
            onValueChange = setPassword,
            label = { Text("Kata Sandi") },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Default.Visibility
                else
                    Icons.Default.VisibilityOff

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, contentDescription = null)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = null)
            }
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = checked, onCheckedChange = onCheckedChange)
                Text(
                    "Ingat saya",
                    style = TextStyle(
                        fontFamily = interFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(500),
                    ),
                )
            }
            TextButton(onClick = {}) {
                Text("Lupa kata sandi?",
                    style = TextStyle(
                    fontFamily = interFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                ),)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick =  onLoginClick ,
                modifier = Modifier.fillMaxWidth(),
                enabled = isFieldsEmpty
            ) {
                Text("Login")
            }
            Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Belum punya akun?",
                style = TextStyle(
                    fontFamily = interFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(500),
                )
            )
            TextButton(onClick = onSignUpClick) {
                Text(
                    "Daftar sekarang",
                    style = TextStyle(
                        fontFamily = interFontFamily,
                        fontSize = 15.sp,
                        fontWeight = FontWeight(500),
                    )
                )
            }

        }
        Text(
            "Atau masuk dengan :",
            style = TextStyle(
                fontFamily = interFontFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight(500),
            )
        )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { /* Handle Google login */ }) {
                    Image(painter = painterResource(id = R.drawable.google), contentDescription = "Google")
                }
                Spacer(modifier = Modifier.width(16.dp))
                IconButton(onClick = { /* Handle Facebook login */ }) {
                    Image(painter = painterResource(id = R.drawable.facebook), contentDescription = "Facebook")
                }
            }
        }
    }


//        Button(
//            onClick = onLoginClick,
//            modifier = Modifier.fillMaxWidth(),
//            enabled = isFieldsEmpty
//        ) {
//            Text("Login")
//        }
//        AlternativeLoginOptions(
//            onIconClick = { index ->
//                when (index) {
//                    0 -> {
//                        Toast.makeText(context, "Facebook Login Click", Toast.LENGTH_SHORT).show()
//                    }
//                    1 -> {
//                        Toast.makeText(context, "Google Login Click", Toast.LENGTH_SHORT).show()
//                    }
//                }
//            },
//            onSignUpClick = onSignUpClick,
//            modifier = Modifier
//                .fillMaxSize()
//                .wrapContentSize(align = Alignment.BottomCenter)
//        )
//    }
//}
//
//
//@Composable
//fun AlternativeLoginOptions(
//    onIconClick: (index: Int) -> Unit,
//    onSignUpClick: () -> Unit,
//    modifier: Modifier = Modifier,
//) {
//    val iconList = listOf(
//        R.drawable.facebook,
//        R.drawable.google,
//    )
//    Column(
//        modifier = modifier.fillMaxWidth(),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Row(
//            horizontalArrangement = Arrangement.Center,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            Text("Belum punya akun?")
//            TextButton(onClick = onSignUpClick) {
//                Text("Daftar sekarang")
//            }
//        }
//        Text("Atau masuk dengan")
//        Row(horizontalArrangement = Arrangement.SpaceEvenly) {
//            iconList.forEachIndexed { index, iconResId ->
//
//                Icon(
//                    painter = painterResource(iconResId),
//                    contentDescription = "alternative Login",
//                    modifier = Modifier
//                        .size(32.dp)
//                        .clickable {
//                            onIconClick(index)
//                        }
//                        .clip(CircleShape)
//                )
//                Spacer(Modifier.width(defaultPadding))
//            }
//        }
//
//    }
//
//}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPrev() {
    IndoventureAppTheme {
        LoginScreen(onLoginClick = { /*TODO*/ }) {
        }
    }
}
