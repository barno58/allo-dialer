package com.goodu.allo.features.call.incoming

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.core.view.WindowCompat
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class IncomingCallActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // عرض المحتوى خلف النظام (لملء الشاشة)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // جلب رقم الهاتف من Intent
        val phoneNumber = intent?.getStringExtra("phone_number") ?: ""

        setContent {
            LaunchedEffect(Unit) {
                // أي تحضيرات إضافية عند فتح الشاشة
            }
            IncomingCallScreen(phoneNumber = phoneNumber)
        }
    }
}
