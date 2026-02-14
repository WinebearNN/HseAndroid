package com.education.hse.navigation

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.navigation.NavController

class WebRouter(
      private val context: Context,
      private val navController: NavController,
) {

      fun navigate(
            link: String,
      ) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))


            val encodedUrl = Uri.encode(link)


            val result = intent.resolveActivity(context.packageManager)

            if (result != null) {
                  try {
                        context.startActivity(intent)
                  } catch (e: Exception) {
                        navController.navigate("webview/$encodedUrl")
                  }
            } else {
                  navController.navigate("webview/$encodedUrl")
            }

      }
}