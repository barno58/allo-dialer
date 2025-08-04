package com.goodu.allo.features.call.outgoing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.model.CallLog
import com.goodu.allo.data.model.Contact
import com.goodu.allo.data.repository.CallRepository
import com.goodu.allo.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OutgoingCallViewModel @Inject constructor(
    private val contactRepository: ContactRepository,
    private val callRepository: CallRepository
) : ViewModel() {

    sealed class CallState {
        object IDLE : CallState()
        object DIALING : CallState()
        object ACTIVE : CallState()
        object ENDED : CallState()
    }

    private val _contact = MutableStateFlow<Contact?>(null)
    val contact: StateFlow<Contact?> = _contact

    private val _callState = MutableStateFlow<CallState>(CallState.IDLE)
    val callState: StateFlow<CallState> = _callState

    private val _isMuted = MutableStateFlow(false)
    val isMuted: StateFlow<Boolean> = _isMuted

    private val _isSpeakerOn = MutableStateFlow(false)
    val isSpeakerOn: StateFlow<Boolean> = _isSpeakerOn

    private val _callDuration = MutableStateFlow(0L)
    val callDuration: StateFlow<Long> = _callDuration

    private val _isConferenceCall = MutableStateFlow(false)
    val isConferenceCall: StateFlow<Boolean> = _isConferenceCall

    private var timerJob: Job? = null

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

    fun startCall() {
        _callState.value = CallState.DIALING
        viewModelScope.launch {
            // Simulate call connecting (2 seconds)
            delay(2000)
            _callState.value = CallState.ACTIVE
            startCallTimer()
        }
    }

    fun answerOngoingCall() {
        _callState.value = CallState.ACTIVE
        startCallTimer()
    }

    private fun startCallTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_callState.value == CallState.ACTIVE) {
                delay(1000)
                _callDuration.value += 1
            }
        }
    }

    fun toggleMute() {
        _isMuted.value = !_isMuted.value
    }

    fun toggleSpeaker() {
        _isSpeakerOn.value = !_isSpeakerOn.value
    }

    fun addCall() {
        _isConferenceCall.value = true
        // TODO: Implement actual conference call logic
    }

    fun sendQuickMessage() {
        // TODO: Implement quick message sending
    }

    fun endCall() {
        timerJob?.cancel()
        _callState.value = CallState.ENDED
        saveCallLog()
    }

    private fun saveCallLog() {
        viewModelScope.launch {
            _contact.value?.let { contact ->
                callRepository.saveCall(
                    CallLog(
                        phoneNumber = contact.phoneNumber,
                        contactName = contact.name,
                        callType = when (_callState.value) {
                            CallState.ACTIVE -> CallLog.CallType.OUTGOING
                            else -> CallLog.CallType.MISSED
                        },
                        date = System.currentTimeMillis(),
                        duration = _callDuration.value
                    )
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}