package com.goodu.allo.features.keypad

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class KeypadViewModel @Inject constructor(
    private val contactRepository: ContactRepository
) : ViewModel() {

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber

    private val _contactName = MutableStateFlow<String?>(null)
    val contactName: StateFlow<String?> = _contactName

    private val _isDeleteEnabled = MutableStateFlow(false)
    val isDeleteEnabled: StateFlow<Boolean> = _isDeleteEnabled

    init {
        setupNumberWatcher()
    }

    private fun setupNumberWatcher() {
        _phoneNumber
            .debounce(300)
            .onEach { number ->
                _isDeleteEnabled.value = number.isNotEmpty()
                if (number.length >= 3) {
                    lookupContact(number)
                } else {
                    _contactName.value = null
                }
            }
            .launchIn(viewModelScope)
    }

    private fun lookupContact(number: String) {
        viewModelScope.launch {
            contactRepository.getContactByNumber(number)?.let { contact ->
                _contactName.value = contact.name
            } ?: run {
                _contactName.value = null
            }
        }
    }

    fun appendNumber(number: Char) {
        _phoneNumber.value += number
    }

    fun deleteLastChar() {
        if (_phoneNumber.value.isNotEmpty()) {
            _phoneNumber.value = _phoneNumber.value.dropLast(1)
        }
    }

    fun clearNumber() {
        _phoneNumber.value = ""
    }
}