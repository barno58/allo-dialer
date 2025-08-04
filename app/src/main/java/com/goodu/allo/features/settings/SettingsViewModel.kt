package com.goodu.allo.features.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.repository.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    private val _themeMode = MutableStateFlow(0)
    val themeMode: StateFlow<Int> = _themeMode

    private val _language = MutableStateFlow("en")
    val language: StateFlow<String> = _language

    private val _notificationEnabled = MutableStateFlow(true)
    val notificationEnabled: StateFlow<Boolean> = _notificationEnabled

    private val _vibrationEnabled = MutableStateFlow(true)
    val vibrationEnabled: StateFlow<Boolean> = _vibrationEnabled

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            preferencesRepository.getTheme().collect { theme ->
                _themeMode.value = theme
            }

            preferencesRepository.getLanguage().collect { lang ->
                _language.value = lang
            }

            preferencesRepository.notificationPrefs.collect { prefs ->
                _notificationEnabled.value = prefs.isEnabled
                _vibrationEnabled.value = prefs.isVibrationEnabled
            }
        }
    }

    fun setTheme(theme: Int) {
        viewModelScope.launch {
            preferencesRepository.setTheme(theme)
        }
    }

    fun setLanguage(language: String) {
        viewModelScope.launch {
            preferencesRepository.setLanguage(language)
        }
    }

    fun toggleNotifications(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPrefs(
                isEnabled = enabled,
                isVibrationEnabled = vibrationEnabled.value
            )
        }
    }

    fun toggleVibration(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.updateNotificationPrefs(
                isEnabled = notificationEnabled.value,
                isVibrationEnabled = enabled
            )
        }
    }
}