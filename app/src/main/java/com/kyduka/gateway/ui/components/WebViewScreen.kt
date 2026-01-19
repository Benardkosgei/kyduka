package com.kyduka.gateway.ui.components

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.webkit.*
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.webkit.WebSettingsCompat
import androidx.webkit.WebViewFeature
import com.kyduka.gateway.viewmodel.WebViewViewModel

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun WebViewScreen(
    viewModel: WebViewViewModel,
    onBackPressed: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as Activity
    
    val pullRefreshState = rememberPullRefreshState(
        refreshing = viewModel.isLoading,
        onRefresh = { viewModel.reload() }
    )
    
    // Handle back button press
    BackHandler(enabled = true) {
        if (!viewModel.goBack()) {
            onBackPressed()
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pullRefresh(pullRefreshState)
    ) {
        when {
            viewModel.hasError -> {
                ErrorScreen(
                    message = viewModel.errorMessage,
                    onRetry = { viewModel.retryLoad(context) }
                )
            }
            else -> {
                AndroidView(
                    factory = { context ->
                        WebView(context).apply {
//                            viewModel.setWebView(this)
                            viewModel.assignWebView(this)

                            setupWebView(this, viewModel, activity)
                            viewModel.checkNetworkAndLoad(context)
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        
        // Loading indicator
        if (viewModel.isLoading && !viewModel.hasError) {
            LoadingScreen()
        }
        
        // Pull refresh indicator
        PullRefreshIndicator(
            refreshing = viewModel.isLoading,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter),
            contentColor = MaterialTheme.colorScheme.primary
        )
    }
}

private fun setupWebView(
    webView: WebView,
    viewModel: WebViewViewModel,
    activity: Activity
) {
    webView.apply {
        settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            loadWithOverviewMode = true
            useWideViewPort = true
            builtInZoomControls = false
            displayZoomControls = false
            setSupportZoom(false)
            allowFileAccess = true
            allowContentAccess = true
            mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
            
            // Enable responsive design
            useWideViewPort = true
            loadWithOverviewMode = true
            
            // Improve performance
            cacheMode = WebSettings.LOAD_DEFAULT
            setRenderPriority(WebSettings.RenderPriority.HIGH)
            
            // Security settings
            allowFileAccessFromFileURLs = false
            allowUniversalAccessFromFileURLs = false
        }
        
        // Enable dark mode support if available
        if (WebViewFeature.isFeatureSupported(WebViewFeature.FORCE_DARK)) {
            WebSettingsCompat.setForceDark(settings, WebSettingsCompat.FORCE_DARK_AUTO)
        }
        
        webViewClient = KydukaWebViewClient(viewModel, activity)
        webChromeClient = KydukaWebChromeClient(viewModel)
    }
}

private class KydukaWebViewClient(
    private val viewModel: WebViewViewModel,
    private val activity: Activity
) : WebViewClient() {
    
    override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
        val url = request?.url?.toString() ?: return false
        
        return when {
            // Allow Kyduka domain
            viewModel.isKydukaUrl(url) -> {
                false // Let WebView handle it
            }
            // Handle external links
            url.startsWith("mailto:") || url.startsWith("tel:") -> {
                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    activity.startActivity(intent)
                } catch (e: Exception) {
                    // Handle error
                }
                true
            }
            // Handle other external links
            else -> {
                try {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    activity.startActivity(intent)
                } catch (e: Exception) {
                    // Handle error
                }
                true
            }
        }
    }
    
    override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
        super.onPageStarted(view, url, favicon)
        viewModel.updateLoadingState(true)
        url?.let { viewModel.updateCurrentUrl(it) }
    }
    
    override fun onPageFinished(view: WebView?, url: String?) {
        super.onPageFinished(view, url)
        viewModel.updateLoadingState(false)
        viewModel.updateCanGoBack(view?.canGoBack() ?: false)
    }
    
    override fun onReceivedError(
        view: WebView?,
        request: WebResourceRequest?,
        error: WebResourceError?
    ) {
        super.onReceivedError(view, request, error)
        if (request?.isForMainFrame == true) {
            viewModel.showError("Failed to load page")
        }
    }
    
    override fun onReceivedHttpError(
        view: WebView?,
        request: WebResourceRequest?,
        errorResponse: WebResourceResponse?
    ) {
        super.onReceivedHttpError(view, request, errorResponse)
//        if (request?.isForMainFrame == true && errorResponse?.statusCode in 400..599) {
//            viewModel.showError("Server error: ${errorResponse.statusCode}")
//        }
        if (request?.isForMainFrame == true && errorResponse?.statusCode in 400..599) {
            viewModel.showError("Server error: ${errorResponse?.statusCode}")
        }

    }
}

private class KydukaWebChromeClient(
    private val viewModel: WebViewViewModel
) : WebChromeClient() {
    
    override fun onProgressChanged(view: WebView?, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        viewModel.updateLoadingState(newProgress < 100)
    }
    
    // Handle file upload
    override fun onShowFileChooser(
        webView: WebView?,
        filePathCallback: ValueCallback<Array<Uri>>?,
        fileChooserParams: FileChooserParams?
    ): Boolean {
        // This would typically open a file chooser
        // For now, we'll return false to use default behavior
        return false
    }
    
    override fun onPermissionRequest(request: PermissionRequest?) {
        // Handle permission requests for camera, microphone, etc.
        request?.deny() // Deny by default, implement as needed
    }
}
