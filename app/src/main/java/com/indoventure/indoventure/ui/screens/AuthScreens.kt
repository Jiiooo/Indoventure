package com.indoventure.indoventure.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.components.BackTopBar
import com.indoventure.indoventure.ui.components.BrandName
import com.indoventure.indoventure.ui.components.FormField
import com.indoventure.indoventure.ui.components.PasswordField

/** Kerangka formulir: bisa digulir dan tidak tertutup keyboard. */
@Composable
fun FormScaffold(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Scaffold(topBar = { BackTopBar(title, onBack) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .consumeWindowInsets(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content,
        )
    }
}

@Composable
fun LoginScreen(onBack: () -> Unit, onLogin: () -> Unit, onSignUp: () -> Unit) {
    var user by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    FormScaffold(stringResource(R.string.login), onBack) {
        BrandName()
        FormField(user, { user = it }, stringResource(R.string.name_or_email), keyboardType = KeyboardType.Email)
        PasswordField(password, { password = it }, stringResource(R.string.password))
        Button(
            onClick = onLogin,
            enabled = user.isNotBlank() && password.isNotBlank(),
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
        ) { Text(stringResource(R.string.login)) }
        Text(
            stringResource(R.string.login_hint),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        TextButton(onClick = onSignUp) { Text(stringResource(R.string.no_account)) }
    }
}

@Composable
fun SignUpScreen(onBack: () -> Unit, onDone: () -> Unit) {
    var firstName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirm by rememberSaveable { mutableStateOf("") }
    var agree by rememberSaveable { mutableStateOf(false) }
    var mismatch by rememberSaveable { mutableStateOf(false) }
    val complete = listOf(firstName, lastName, email, password, confirm).all { it.isNotBlank() } && agree

    FormScaffold(stringResource(R.string.sign_up), onBack) {
        FormField(firstName, { firstName = it }, stringResource(R.string.first_name))
        FormField(lastName, { lastName = it }, stringResource(R.string.last_name))
        FormField(email, { email = it }, stringResource(R.string.email), keyboardType = KeyboardType.Email)
        PasswordField(password, { password = it; mismatch = false }, stringResource(R.string.password))
        PasswordField(
            confirm,
            { confirm = it; mismatch = false },
            stringResource(R.string.confirm_password),
            error = if (mismatch) stringResource(R.string.password_mismatch) else null,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .toggleable(value = agree, role = Role.Checkbox, onValueChange = { agree = it }),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(checked = agree, onCheckedChange = null)
            Spacer(Modifier.width(12.dp))
            Text(stringResource(R.string.agree_terms), style = MaterialTheme.typography.bodyMedium)
        }
        Button(
            onClick = {
                mismatch = password != confirm
                if (!mismatch) onDone()
            },
            enabled = complete,
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
        ) { Text(stringResource(R.string.sign_up)) }
        TextButton(onClick = onBack) { Text(stringResource(R.string.have_account)) }
    }
}
