package com.goodu.allo.features.settings.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.repository.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    sealed class ThemeMode(val value: Int, val displayName: String) {
        object Light : ThemeMode(0, "Light")
        object Dark : ThemeMode(1, "Dark")
        object System : ThemeMode(2, "System")
    }

    private val _currentTheme = MutableStateFlow<ThemeMode>(ThemeMode.System)
    val currentTheme: StateFlow<ThemeMode> = _currentTheme

    private val _isUpdating = MutableStateFlow(false)
    val isUpdating: StateFlow<Boolean> = _isUpdating

    init {
        loadCurrentTheme()
    }

    private fun loadCurrentTheme() {
        viewModelScope.launch {
            preferencesRepository.getTheme().collect { themeValue ->
                _currentTheme.value = when (themeValue) {
                    ThemeMode.Light.value -> ThemeMode.Light
                    ThemeMode.Dark.value -> ThemeMode.Dark
                    else -> ThemeMode.System
                }
            }
        }
    }

    fun setAppTheme(themeMode: ThemeMode) {
        _isUpdating.value = true
        viewModelScope.launch {
            preferencesRepository.setTheme(themeMode.value)
            _isUpdating.value = false
        }
    }

    fun getAvailableThemes(): List<ThemeMode> {
        return listOf(ThemeMode.Light, ThemeMode.Dark, ThemeMode.System)
    }
}