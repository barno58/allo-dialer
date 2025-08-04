package com.goodu.allo

import android.app.Activity
import android.app.Application
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.annotation.OptIn
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.content.getSystemService
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.goodu.allo.navigation.MainNavGraph
import com.goodu.allo.ui.theme.AlloTheme
import com.goodu.allo.utils.CallNotificationManager
import com.goodu.allo.utils.LocaleHelper
import com.goodu.allo.utils.ThemeHelper
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AlloApp : Application() {
    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
        LocaleHelper.setLocale(
            this,
            LocaleHelper.getPersistedLanguage(this)
        )
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val callChannel = NotificationChannel(
                CallNotificationManager.CALL_CHANNEL_ID,
                CallNotificationManager.CALL_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Incoming and ongoing call notifications"
                setShowBadge(true)
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }

            val notificationManager = getSystemService<NotificationManager>()
            notificationManager?.createNotificationChannel(callChannel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlloAppContent() {
    val context = LocalContext.current
    val activity = context as Activity
    val view = LocalView.current
    val darkTheme = isSystemInDarkTheme()

    DisposableEffect(Unit) {
        WindowCompat.setDecorFitsSystemWindows(activity.window, false)
        ThemeHelper.applySystemBarColors(
            activity,
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.surface
        )
        onDispose { }
    }

    AlloTheme(darkTheme = darkTheme) {
        val navController = rememberNavController()
        MainNavGraph(navController = navController)
    }
}
