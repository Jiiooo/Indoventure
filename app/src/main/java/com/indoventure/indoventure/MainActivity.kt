package com.indoventure.indoventure

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.indoventure.indoventure.ui.theme.IndoventureAppTheme
import com.indoventure.indoventure.views.App

class MainActivity : ComponentActivity() {

//    private lateinit var webView: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setContent {
            IndoventureAppTheme {
                MaterialTheme(colorScheme = colorScheme, typography = typography, shapes = MaterialTheme.shapes, content = {})
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    App()
                }
            }
        }
//        setContentView(R.layout.activity_main)
//        webView = findViewById(R.id.webView)
//        setupWebView()
//        loadChatHtml()
    }
//    @SuppressLint("SetJavaScriptEnabled")
//    private fun setupWebView() {
//        webView.settings.javaScriptEnabled = true
//        webView.webChromeClient = WebChromeClient()
//        webView.webViewClient = object : WebViewClient() {
//            override fun onReceivedError(
//                view: WebView?,
//                errorCode: Int,
//                description: String?,
//                failingUrl: String?
//            ) {
//                super.onReceivedError(view, errorCode, description, failingUrl)
//                // Handle errors, including ERR_CLEARTEXT_NOT_PERMITTED
//                Toast.makeText(
//                    this@MainActivity,
//                    "Error loading page: $description",
//                    Toast.LENGTH_SHORT
//                ).show()
//            }
//        }
//    }
//    private fun loadChatHtml() {
//        // Load the HTML file containing the chat interface from the assets directory
//        webView.loadUrl("file:///android_asset/chat.html")
//    }
}

