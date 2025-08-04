package com.goodu.allo.utils

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.goodu.allo.R
import com.goodu.allo.features.call.CallService
import com.goodu.allo.features.call.incoming.IncomingCallActivity

class CallNotificationManager(private val context: Context) {

    companion object {
        const val CALL_NOTIFICATION_ID = 1001
        const val CALL_CHANNEL_ID = "allo_call_channel"
        const val CALL_CHANNEL_NAME = "Call Notifications"
    }

    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CALL_CHANNEL_ID,
                CALL_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Incoming and ongoing call notifications"
                setShowBadge(true)
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun buildForegroundNotification(): Notification {
        return NotificationCompat.Builder(context, CALL_CHANNEL_ID)
            .setContentTitle(context.getString(R.string.app_name))
            .setContentText("Call service is running")
            .setSmallIcon(R.drawable.ic_call_notification)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    fun showCallNotification(phoneNumber: String, isIncoming: Boolean) {
        val intent = if (isIncoming) {
            Intent(context, IncomingCallActivity::class.java).apply {
                putExtra("phoneNumber", phoneNumber)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        } else {
            Intent(context, CallService::class.java).apply {
                action = CallService.ACTION_END_CALL
            }
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CALL_CHANNEL_ID)
            .setContentTitle(if (isIncoming) "Incoming call" else "Ongoing call")
            .setContentText(phoneNumber)
            .setSmallIcon(R.drawable.ic_call_notification)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_CALL)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setFullScreenIntent(pendingIntent, true)
            .addAction(
                NotificationCompat.Action(
                    R.drawable.ic_call_end,
                    "End Call",
                    getEndCallPendingIntent()
                )
            )
            .setOngoing(true)
            .build()

        notificationManager.notify(CALL_NOTIFICATION_ID, notification)
    }

    private fun getEndCallPendingIntent(): PendingIntent {
        val intent = Intent(context, CallService::class.java).apply {
            action = CallService.ACTION_END_CALL
        }
        return PendingIntent.getService(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun dismissCallNotification() {
        notificationManager.cancel(CALL_NOTIFICATION_ID)
    }
}