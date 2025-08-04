package com.goodu.allo.features.call

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.telecom.Call
import androidx.core.app.NotificationCompat
import com.goodu.allo.R
import com.goodu.allo.data.model.CallLog.CallType
import com.goodu.allo.data.repository.CallRepository
import com.goodu.allo.data.repository.ContactRepository
import com.goodu.allo.utils.CallNotificationManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@AndroidEntryPoint
class CallService : Service() {

    @Inject lateinit var callRepository: CallRepository
    @Inject lateinit var contactRepository: ContactRepository
    @Inject lateinit var notificationManager: CallNotificationManager

    private var currentCall: Call? = null
    private var callStartTime: Long = 0
    private var callType: CallType = CallType.OUTGOING

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForeground(
            CallNotificationManager.CALL_NOTIFICATION_ID,
            notificationManager.buildForegroundNotification()
        )
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        intent?.let { handleIntent(it) }
        return START_STICKY
    }

    private fun handleIntent(intent: Intent) {
        when (intent.action) {
            ACTION_START_OUTGOING_CALL -> handleOutgoingCall(intent)
            ACTION_START_INCOMING_CALL -> handleIncomingCall(intent)
            ACTION_END_CALL -> endCall()
        }
    }

    private fun handleOutgoingCall(intent: Intent) {
        val phoneNumber = intent.getStringExtra(EXTRA_PHONE_NUMBER) ?: return
        callType = CallType.OUTGOING
        startCall(phoneNumber)
    }

    private fun handleIncomingCall(intent: Intent) {
        val phoneNumber = intent.getStringExtra(EXTRA_PHONE_NUMBER) ?: return
        callType = CallType.INCOMING
        startCall(phoneNumber)
    }

    private fun startCall(phoneNumber: String) {
        callStartTime = System.currentTimeMillis()
        notificationManager.showCallNotification(phoneNumber, callType)

        // TODO: Implement actual call logic using TelecomManager
    }

    private fun endCall() {
        val duration = (System.currentTimeMillis() - callStartTime) / 1000
        val phoneNumber = currentCall?.details?.handle?.schemeSpecificPart ?: ""

        CoroutineScope(Dispatchers.IO).launch {
            contactRepository.getContactByNumber(phoneNumber)?.let { contact ->
                saveCallLog(contact.name, phoneNumber, duration)
            } ?: saveCallLog(null, phoneNumber, duration)

            stopForeground(true)
            stopSelf()
        }
    }

    private suspend fun saveCallLog(
        contactName: String?,
        phoneNumber: String,
        duration: Long
    ) {
        callRepository.saveCall(
            CallLog(
                phoneNumber = phoneNumber,
                contactName = contactName,
                callType = callType,
                date = Date(),
                duration = duration
            )
        )
    }

    companion object {
        const val ACTION_START_OUTGOING_CALL = "start_outgoing_call"
        const val ACTION_START_INCOMING_CALL = "start_incoming_call"
        const val ACTION_END_CALL = "end_call"
        const val EXTRA_PHONE_NUMBER = "phone_number"

        fun startOutgoingCall(context: Context, phoneNumber: String) {
            val intent = Intent(context, CallService::class.java).apply {
                action = ACTION_START_OUTGOING_CALL
                putExtra(EXTRA_PHONE_NUMBER, phoneNumber)
            }
            context.startService(intent)
        }

        fun startIncomingCall(context: Context, phoneNumber: String) {
            val intent = Intent(context, CallService::class.java).apply {
                action = ACTION_START_INCOMING_CALL
                putExtra(EXTRA_PHONE_NUMBER, phoneNumber)
            }
            context.startService(intent)
        }

        fun endCall(context: Context) {
            val intent = Intent(context, CallService::class.java).apply {
                action = ACTION_END_CALL
            }
            context.startService(intent)
        }
    }
}