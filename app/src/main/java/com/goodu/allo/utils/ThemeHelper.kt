package com.goodu.allo.utils

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

object ThemeHelper {

    @Composable
    fun isDarkTheme(): Boolean {
        return isSystemInDarkTheme()
    }

    fun applySystemBarColors(activity: Activity, statusBarColor: Color, navigationBarColor: Color) {
        activity.window?.let { window ->
            window.statusBarColor = statusBarColor.hashCode()
            window.navigationBarColor = navigationBarColor.hashCode()
            WindowCompat.getInsetsController(window, window.decorView)?.apply {
                isAppearanceLightStatusBars = !isDarkTheme()
                isAppearanceLightNavigationBars = !isDarkTheme()
            }
        }
    }

    @Composable
    fun getStatusBarColor(): Color {
        return if (isDarkTheme()) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.primary
        }
    }

    @Composable
    fun getNavigationBarColor(): Color {
        return if (isDarkTheme()) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.surface
        }
    }

    fun setTransparentSystemBars(activity: Activity) {
        activity.window?.let { window ->
            WindowCompat.setDecorFitsSystemWindows(window, false)
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
        }
    }
}