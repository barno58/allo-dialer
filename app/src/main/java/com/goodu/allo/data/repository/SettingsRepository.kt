package com.goodu.allo.data.repository

import com.goodu.allo.data.datasource.PreferencesDataSource
import com.goodu.allo.data.model.NotificationPrefs
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SettingsRepository @Inject constructor(
    private val preferencesDataSource: PreferencesDataSource
) {
    val notificationPrefs: Flow<NotificationPrefs>
        get() = preferencesDataSource.notificationPrefs

    suspend fun updateNotificationPrefs(prefs: NotificationPrefs) {
        preferencesDataSource.updateNotificationPrefs(prefs)
    }

    suspend fun setTheme(theme: Int) {
        preferencesDataSource.setTheme(theme)
    }

    fun getTheme(): Flow<Int> {
        return preferencesDataSource.getTheme()
    }

    suspend fun setLanguage(language: String) {
        preferencesDataSource.setLanguage(language)
    }

    fun getLanguage(): Flow<String> {
        return preferencesDataSource.getLanguage()
    }

    suspend fun toggleNotificationStatus() {
        notificationPrefs.collect { prefs ->
            updateNotificationPrefs(prefs.copy(isEnabled = !prefs.isEnabled))
        }
    }

    suspend fun toggleVibrationStatus() {
        notificationPrefs.collect { prefs ->
            updateNotificationPrefs(prefs.copy(isVibrationEnabled = !prefs.isVibrationEnabled))
        }
    }
}