@file:OptIn(ExperimentalMaterial3Api::class)

package com.indoventure.indoventure.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.components.FormField
import com.indoventure.indoventure.ui.components.PasswordField
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(onEditProfile: () -> Unit, onLogout: () -> Unit) {
    var notifications by rememberSaveable { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val unavailable: () -> Unit = {
        scope.launch { snackbar.showSnackbar(context.getString(R.string.feature_unavailable)) }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.menu_akun)) }) },
        snackbarHost = { SnackbarHost(snackbar) },
        contentWindowInsets = WindowInsets(0),
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            Column(
                Modifier.fillMaxWidth().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(
                    Icons.Filled.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier.size(96.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
                Text(stringResource(R.string.guest), style = MaterialTheme.typography.titleLarge)
            }
            SettingItem(Icons.Filled.AccountCircle, R.string.my_account, Modifier.clickable(onClick = onEditProfile))
            SettingItem(
                Icons.Filled.Notifications,
                R.string.notifications,
                Modifier.toggleable(value = notifications, role = Role.Switch) { notifications = it },
            ) { Switch(checked = notifications, onCheckedChange = null) }
            SettingItem(Icons.Filled.Language, R.string.language, Modifier.clickable(onClick = unavailable))
            SettingItem(Icons.AutoMirrored.Filled.HelpOutline, R.string.help, Modifier.clickable(onClick = unavailable))
            SettingItem(Icons.AutoMirrored.Filled.ExitToApp, R.string.logout, Modifier.clickable(onClick = onLogout))
        }
    }
}

@Composable
private fun SettingItem(
    icon: ImageVector,
    title: Int,
    modifier: Modifier,
    trailing: @Composable (() -> Unit)? = null,
) {
    ListItem(
        headlineContent = { Text(stringResource(title)) },
        leadingContent = { Icon(icon, contentDescription = null) },
        trailingContent = trailing,
        modifier = modifier,
    )
}

@Composable
fun EditProfileScreen(onBack: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    FormScaffold(stringResource(R.string.edit_profile), onBack) {
        FormField(name, { name = it }, stringResource(R.string.name))
        FormField(email, { email = it }, stringResource(R.string.email), keyboardType = KeyboardType.Email)
        FormField(phone, { phone = it }, stringResource(R.string.phone), keyboardType = KeyboardType.Phone)
        PasswordField(password, { password = it }, stringResource(R.string.password))
        val context = LocalContext.current
        Button(
            onClick = {
                android.widget.Toast.makeText(context, R.string.feature_unavailable, android.widget.Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
        ) { Text(stringResource(R.string.save)) }
        TextButton(onClick = onBack) { Text(stringResource(R.string.cancel)) }
    }
}
