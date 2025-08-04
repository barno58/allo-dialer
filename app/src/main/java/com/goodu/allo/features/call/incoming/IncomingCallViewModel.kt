package com.goodu.allo.features.call.incoming

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.model.Contact
import com.goodu.allo.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IncomingCallViewModel @Inject constructor(
    private val contactRepository: ContactRepository
) : ViewModel() {

    private val _contact = MutableStateFlow<Contact?>(null)
    val contact: StateFlow<Contact?> = _contact

    private val _callState = MutableStateFlow(CallState.RINGING)
    val callState: StateFlow<CallState> = _callState

    fun loadContact(phoneNumber: String) {
        viewModelScope.launch {
            contactRepository.getContactByNumber(phoneNumber)?.let { contact ->
                _contact.value = contact
            } ?: run {
                // Create temporary contact if not found
                _contact.value = Contact(
                    name = phoneNumber,
                    phoneNumber = phoneNumber
                )
            }
        }
    }

    fun answerCall() {
        _callState.value = CallState.ACTIVE
        // TODO: Implement actual call answering logic
    }

    fun rejectCall() {
        _callState.value = CallState.ENDED
        // TODO: Implement call rejection logic
    }

    enum class CallState {
        RINGING, ACTIVE, ENDED
    }
}