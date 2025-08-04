package com.goodu.allo.data.datasource

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.goodu.allo.data.model.NotificationPrefs
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

interface PreferencesDataSource {
    val notificationPrefs: Flow<NotificationPrefs>
    suspend fun updateNotificationPrefs(prefs: NotificationPrefs)
    suspend fun setTheme(theme: Int)
    fun getTheme(): Flow<Int>
    suspend fun setLanguage(language: String)
    fun getLanguage(): Flow<String>
}

class PreferencesDataSourceImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : PreferencesDataSource {

    companion object {
        private val NOTIFICATION_ENABLED = booleanPreferencesKey("notification_enabled")
        private val RINGTONE_URI = stringPreferencesKey("ringtone_uri")
        private val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        private val THEME = intPreferencesKey("app_theme")
        private val LANGUAGE = stringPreferencesKey("app_language")
    }

    override val notificationPrefs: Flow<NotificationPrefs> = dataStore.data.map { preferences ->
        NotificationPrefs(
            isEnabled = preferences[NOTIFICATION_ENABLED] ?: true,
            ringtoneUri = preferences[RINGTONE_URI] ?: "",
            isVibrationEnabled = preferences[VIBRATION_ENABLED] ?: true
        )
    }

    override suspend fun updateNotificationPrefs(prefs: NotificationPrefs) {
        dataStore.edit { preferences ->
            preferences[NOTIFICATION_ENABLED] = prefs.isEnabled
            preferences[RINGTONE_URI] = prefs.ringtoneUri
            preferences[VIBRATION_ENABLED] = prefs.isVibrationEnabled
        }
    }

    override suspend fun setTheme(theme: Int) {
        dataStore.edit { preferences ->
            preferences[THEME] = theme
        }
    }

    override fun getTheme(): Flow<Int> = dataStore.data.map { preferences ->
        preferences[THEME] ?: 0 // 0 for system default
    }

    override suspend fun setLanguage(language: String) {
        dataStore.edit { preferences ->
            preferences[LANGUAGE] = language
        }
    }

    override fun getLanguage(): Flow<String> = dataStore.data.map { preferences ->
        preferences[LANGUAGE] ?: "en" // Default to English
    }
}