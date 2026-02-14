package com.education.hse.ui.screen

import android.graphics.Bitmap
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewScreen(
      url: String,
      onBack: () -> Unit
) {
      var isLoading by remember { mutableStateOf(true) }

      Scaffold(
            topBar = {
                  TopAppBar(
                        title = { Text("Веб-страница") },
                        navigationIcon = {
                              IconButton(onClick = onBack) {
                                    Icon(
                                          imageVector = Icons.Default.ArrowBack,
                                          contentDescription = "Назад"
                                    )
                              }
                        }
                  )
            }
      ) { paddingValues ->
            Box(
                  modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
            ) {
                  AndroidView(
                        factory = { context ->
                              WebView(context).apply {
                                    webViewClient = object : WebViewClient() {
                                          override fun onPageStarted(
                                                view: WebView?,
                                                url: String?,
                                                favicon: Bitmap?
                                          ) {
                                                isLoading = true
                                          }

                                          override fun onPageFinished(view: WebView?, url: String?) {
                                                isLoading = false
                                          }
                                    }

                                    settings.apply {
                                          javaScriptEnabled = true
                                          domStorageEnabled = true
                                          loadWithOverviewMode = true
                                          useWideViewPort = true
                                    }

                                    loadUrl(url)
                              }
                        },
                        modifier = Modifier.fillMaxSize()
                  )

                  if (isLoading) {
                        CircularProgressIndicator(
                              modifier = Modifier.align(Alignment.Center)
                        )
                  }
            }
      }
}
