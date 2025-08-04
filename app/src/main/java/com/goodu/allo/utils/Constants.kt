package com.goodu.allo.utils

object Constants {
    // قيم افتراضية
    const val DEFAULT_RINGTONE_URI = "content://settings/system/ringtone"
    const val DEFAULT_VIBRATION_PATTERN = "0,1000,1000,1000"
    const val DEFAULT_CALL_TIMEOUT = 30000L // 30 ثانية

    // أذونات التطبيق
    const val PERMISSION_REQUEST_CODE = 100
    const val READ_PHONE_STATE_PERMISSION = android.Manifest.permission.READ_PHONE_STATE
    const val CALL_PHONE_PERMISSION = android.Manifest.permission.CALL_PHONE
    const val RECORD_AUDIO_PERMISSION = android.Manifest.permission.RECORD_AUDIO

    // مفاتيح التفضيلات
    const val PREF_THEME_MODE = "theme_mode"
    const val PREF_LANGUAGE = "app_language"
    const val PREF_NOTIFICATION_ENABLED = "notification_enabled"
    const val PREF_VIBRATION_ENABLED = "vibration_enabled"
    const val PREF_RINGTONE_URI = "ringtone_uri"

    // معرّفات التنقل
    const val KEY_CONTACT_ID = "contactId"
    const val KEY_PHONE_NUMBER = "phoneNumber"

    // إعدادات قاعدة البيانات
    const val DATABASE_NAME = "allo_database.db"
    const val DATABASE_VERSION = 1

    // إعدادات الشبكة
    const val API_BASE_URL = "https://api.goodu.com/"
    const val CONNECTION_TIMEOUT = 30L // 30 ثانية
}