package com.goodu.allo.data.model

data class NotificationPrefs(
    val isEnabled: Boolean,
    val ringtoneUri: String,
    val isVibrationEnabled: Boolean,
    val ledColor: String? = "#FF4081", // Default pink color
    val callScreenType: CallScreenType = CallScreenType.FULL_SCREEN
) {
    enum class CallScreenType {
        FULL_SCREEN,
        POPUP,
        MINIMIZED
    }
}