package com.kyduka.gateway

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kyduka.gateway.ui.components.WebViewScreen
import com.kyduka.gateway.ui.theme.KydukaGatewayTheme
import com.kyduka.gateway.viewmodel.WebViewViewModel

class MainActivity : ComponentActivity() {
    
    private var backPressedTime: Long = 0
    private var backToast: Toast? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        
        // Keep the splash screen on-screen for longer period if needed
        splashScreen.setKeepOnScreenCondition {
            false // Set to true if you want to control when splash screen is dismissed
        }
        
        setContent {
            KydukaGatewayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: WebViewViewModel = viewModel()
                    WebViewScreen(
                        viewModel = viewModel,
                        onBackPressed = { handleBackPressed() }
                    )
                }
            }
        }
    }
    
    private fun handleBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            backToast?.cancel()
            finishAffinity()
        } else {
            backToast = Toast.makeText(this, getString(R.string.exit_confirmation), Toast.LENGTH_SHORT)
            backToast?.show()
        }
        backPressedTime = System.currentTimeMillis()
    }
    
    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        // Handle deep links if the app is already running
        intent?.data?.let { uri ->
            if (uri.host == "kyduka.com") {
                // Navigate to the specific URL within the WebView
                // This will be handled by the WebViewViewModel
            }
        }
    }
}
