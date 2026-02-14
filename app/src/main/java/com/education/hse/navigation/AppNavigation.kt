package com.education.hse.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.education.hse.ui.screen.SelectParamsScreen
import com.education.hse.ui.screen.WebViewScreen

@Composable
fun AppNavigation() {
      val navController = rememberNavController()

      NavHost(
            navController = navController,
            startDestination = "select_params"
      ) {
            composable("select_params") {
                  SelectParamsScreen(navController = navController)
            }

            composable(
                  route = "webview/{url}",
                  arguments = listOf(
                        navArgument("url") {
                              type = NavType.StringType
                        }
                  )
            ) { backStackEntry ->
                  val encodedUrl = backStackEntry.arguments?.getString("url") ?: ""
                  val decodedUrl = Uri.decode(encodedUrl)


                  WebViewScreen(
                        url = decodedUrl,
                        onBack = { navController.popBackStack() }
                  )
            }
      }
}
