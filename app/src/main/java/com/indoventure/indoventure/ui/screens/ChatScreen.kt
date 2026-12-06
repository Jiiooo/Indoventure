package com.indoventure.indoventure.ui.screens

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.indoventure.indoventure.R
import com.indoventure.indoventure.ui.components.BackTopBar

@SuppressLint("SetJavaScriptEnabled") // Widget IBM Watson membutuhkan JavaScript.
@Composable
fun ChatScreen(onBack: () -> Unit) {
    var loading by remember { mutableStateOf(true) }
    Scaffold(topBar = { BackTopBar(stringResource(R.string.chat_title), onBack) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            Text(
                stringResource(R.string.chat_note),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(16.dp),
            )
            AndroidView(
                modifier = Modifier.fillMaxWidth().weight(1f),
                factory = { context ->
                    WebView(context).apply {
                        settings.javaScriptEnabled = true
                        // Diperlukan widget Watson untuk menyimpan sesi percakapan.
                        settings.domStorageEnabled = true
                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                loading = true
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                loading = false
                            }
                        }
                        loadUrl("file:///android_asset/chat.html")
                    }
                },
                onRelease = { it.destroy() },
            )
        }
    }
}
