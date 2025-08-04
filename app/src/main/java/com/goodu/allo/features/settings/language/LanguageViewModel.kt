package com.goodu.allo.features.settings.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.repository.PreferencesRepository
import com.goodu.allo.utils.LocaleHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    sealed class Language(val code: String, val displayName: String) {
        object English : Language("en", "English")
        object Arabic : Language("ar", "العربية")
        // يمكن إضافة لغات أخرى هنا
    }

    private val _currentLanguage = MutableStateFlow<Language>(Language.English)
    val currentLanguage: StateFlow<Language> = _currentLanguage

    private val _isChangingLanguage = MutableStateFlow(false)
    val isChangingLanguage: StateFlow<Boolean> = _isChangingLanguage

    init {
        loadCurrentLanguage()
    }

    private fun loadCurrentLanguage() {
        viewModelScope.launch {
            preferencesRepository.getLanguage().collect { langCode ->
                _currentLanguage.value = when (langCode) {
                    "ar" -> Language.Arabic
                    else -> Language.English
                }
            }
        }
    }

    fun setAppLanguage(language: Language) {
        _isChangingLanguage.value = true
        viewModelScope.launch {
            preferencesRepository.setLanguage(language.code)
            LocaleHelper.setLocale(language.code)
            _isChangingLanguage.value = false
        }
    }

    fun getAvailableLanguages(): List<Language> {
        return listOf(Language.English, Language.Arabic)
    }
}