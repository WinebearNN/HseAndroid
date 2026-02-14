package com.education.hse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.education.hse.navigation.AppNavigation
import com.education.hse.ui.screen.SelectParamsScreen
import com.education.hse.ui.theme.HseAndroidTheme

class MainActivity : ComponentActivity() {
      override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                  HseAndroidTheme {
                        AppNavigation()
                  }
            }
      }
}