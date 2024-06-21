package com.indoventure.indoventure.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme
import com.indoventure.indoventure.ui.theme.montserratFontFamily
import com.indoventure.indoventure.ui.theme.poppinsFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavHostController) {
    var notificationEnabled by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }

    if (showEditProfile) {
        EditProfileScreen(onBack = { showEditProfile = false })
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("") },
                    navigationIcon = {
                        IconButton(onClick = {navController.navigate("beranda") }) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                        }
                    },
                )
            },
            content = { paddingValues ->
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 38.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Profile Picture and Account Name
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
                        ) {
                            // Image Composable to load image (if any)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "NOT FOR HANOM",
                            style = TextStyle(
                                fontSize = 20.sp,
                                fontFamily = poppinsFontFamily,
                                fontWeight = FontWeight(400),
                                color = MaterialTheme.colorScheme.onBackground,
                            ),
                        )
                    }

                    // Account Button
                    SettingItem(
                        icon = Icons.Default.AccountCircle,
                        title = "Akun Saya",
                        onClick = { showEditProfile = true }
                    )

                    // Notification Switch
                    SettingItem(
                        icon = Icons.Filled.Notifications,
                        title = "Notifikasi",
                        trailingContent = {
                            Switch(
                                checked = notificationEnabled,
                                onCheckedChange = { notificationEnabled = it }
                            )
                        }
                    )

                    // Language Setting
                    SettingItem(
                        icon = Icons.Default.Language,
                        title = "Bahasa",
                        onClick = { /* Handle Language Click */ }
                    )

                    // Help
                    SettingItem(
                        icon = Icons.AutoMirrored.Filled.HelpOutline,
                        title = "Bantuan",
                        onClick = { /* Handle Help Click */ }
                    )

                    // Logout
                    SettingItem(
                        icon = Icons.AutoMirrored.Filled.ExitToApp,
                        title = "Keluar",
                        onClick = { /* Handle Logout Click */ }
                    )
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBackIos, contentDescription = "Back")
                    }
                },
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f))
                        .align(Alignment.CenterHorizontally)
                ) {
                    // Image Composable to load image (if any)
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    shape = RoundedCornerShape(25),
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(25)
                        )
                )

                OutlinedTextField(
                    shape = RoundedCornerShape(25),
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(25)
                        )
                )
                OutlinedTextField(
                    shape = RoundedCornerShape(25),
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("No. Hp") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(25)
                        )
                )

                OutlinedTextField(
                    shape = RoundedCornerShape(25),
                    value = password,
                    onValueChange = { password = it },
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(25)
                        ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                )
                Spacer(modifier = Modifier.height(35.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = onBack) {
                        Text("Batal")
                    }
                    Button(onClick = { /* Save action */ }) {
                        Text("Simpan")
                    }
                }
            }
        }
    )
}

@Composable
fun SettingItem(
    icon: ImageVector,
    title: String,
    trailingContent: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick != null) { onClick?.invoke() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontFamily = montserratFontFamily,
                    fontWeight = FontWeight(600),
                    color = MaterialTheme.colorScheme.onBackground,
                )
            )
        }
        trailingContent?.invoke()
    }
}

@Preview(showBackground = true)
@Composable
private fun EditProfileScreenPrev() {
    IndoventureAppTheme {
        EditProfileScreen(onBack = {})
    }
}

//@Preview(showBackground = true)
//@Composable
//private fun ProfileScreenPrev() {
//    IndoventureAppTheme {
//        ProfileScreen(navController = rememberNavController())
//    }
//}
