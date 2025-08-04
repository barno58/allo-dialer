package com.goodu.allo.ui.utils

import android.app.Activity
import android.os.Build
import android.view.WindowInsets
import android.view.WindowInsetsController
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

/**
 * الحصول على حواف النظام مع تعديلات للواجهة
 */
@Composable
fun getSystemBarsPadding(): WindowInsets {
    return WindowInsets.systemBars
}

/**
 * تفعيل الوضع الملء الشاشة (Immersive Mode)
 */
fun Activity.enableImmersiveMode() {
    WindowCompat.setDecorFitsSystemWindows(window, false)
    WindowInsetsControllerCompat(window, window.decorView).let { controller ->
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}

/**
 * تعطيل الوضع الملء الشاشة
 */
fun Activity.disableImmersiveMode() {
    WindowCompat.setDecorFitsSystemWindows(window, true)
    WindowInsetsControllerCompat(window, window.decorView).show(WindowInsetsCompat.Type.systemBars())
}

/**
 * ضبط حالة شريط الحالة (Status Bar)
 */
fun Activity.setStatusBarStyle(
    isLight: Boolean = false,
    isTransparent: Boolean = true
) {
    window?.let {
        if (isTransparent) {
            WindowCompat.setDecorFitsSystemWindows(it, false)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val controller = it.insetsController
            controller?.setSystemBarsAppearance(
                if (isLight) WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS else 0,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
            )
        } else {
            @Suppress("DEPRECATION")
            WindowCompat.getInsetsController(it, it.decorView)?.isAppearanceLightStatusBars = isLight
        }
    }
}

/**
 * ضبط حالة شريط التنقل (Navigation Bar)
 */
fun Activity.setNavigationBarStyle(
    isLight: Boolean = false,
    isTransparent: Boolean = true
) {
    window?.let {
        if (isTransparent) {
            WindowCompat.setDecorFitsSystemWindows(it, false)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val controller = it.insetsController
            controller?.setSystemBarsAppearance(
                if (isLight) WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS else 0,
                WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
            )
        } else {
            @Suppress("DEPRECATION")
            WindowCompat.getInsetsController(it, it.decorView)?.isAppearanceLightNavigationBars = isLight
        }
    }
}

/**
 * الحصول على ارتفاع شريط الحالة
 */
@Composable
fun getStatusBarHeight(): Dp {
    val view = LocalView.current
    return if (view.isInEditMode) {
        24.dp // قيمة افتراضية في وضع التصميم
    } else {
        WindowInsets.systemBars
            .getTop(LocalView.current)
            .toDp()
    }
}

/**
 * الحصول على ارتفاع شريط التنقل
 */
@Composable
fun getNavigationBarHeight(): Dp {
    val view = LocalView.current
    return if (view.isInEditMode) {
        48.dp // قيمة افتراضية في وضع التصميم
    } else {
        WindowInsets.systemBars
            .getBottom(LocalView.current)
            .toDp()
    }
}