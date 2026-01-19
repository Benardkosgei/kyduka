package com.kyduka.gateway.viewmodel

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.webkit.WebView
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class WebViewViewModel : ViewModel() {
    
    companion object {
        const val KYDUKA_URL = "https://kyduka.com/"
        const val KYDUKA_DOMAIN = "kyduka.com"
    }
    
    var isLoading by mutableStateOf(true)
        private set
    
    var hasError by mutableStateOf(false)
        private set
    
    var errorMessage by mutableStateOf("")
        private set
    
    var webView: WebView? by mutableStateOf(null)
        private set
    
    var canGoBack by mutableStateOf(false)
        private set
    
    var currentUrl by mutableStateOf(KYDUKA_URL)
        private set
    
//    fun setWebView(webView: WebView) {
//        this.webView = webView
//    }
fun assignWebView(webView: WebView) {
    this.webView = webView
}


    fun updateLoadingState(loading: Boolean) {
        isLoading = loading
        if (!loading) {
            hasError = false
        }
    }
    
    fun updateCanGoBack(canGoBack: Boolean) {
        this.canGoBack = canGoBack
    }
    
    fun updateCurrentUrl(url: String) {
        currentUrl = url
    }
    
    fun showError(message: String) {
        hasError = true
        isLoading = false
        errorMessage = message
    }
    
    fun hideError() {
        hasError = false
        errorMessage = ""
    }
    
    fun goBack(): Boolean {
        return webView?.let { webView ->
            if (webView.canGoBack()) {
                webView.goBack()
                true
            } else {
                false
            }
        } ?: false
    }
    
    fun reload() {
        hideError()
        webView?.reload()
    }
    
    fun loadUrl(url: String = KYDUKA_URL) {
        hideError()
        webView?.loadUrl(url)
    }
    
    fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false
        return when {
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }
    }
    
    fun checkNetworkAndLoad(context: Context) {
        viewModelScope.launch {
            if (isNetworkAvailable(context)) {
                loadUrl()
            } else {
                showError("No Internet Connection")
            }
        }
    }
    
    fun retryLoad(context: Context) {
        viewModelScope.launch {
            isLoading = true
            delay(500) // Brief delay for UX
            checkNetworkAndLoad(context)
        }
    }
    
    fun isKydukaUrl(url: String?): Boolean {
        return url?.contains(KYDUKA_DOMAIN) == true
    }
}
