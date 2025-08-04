package com.goodu.allo.features.contacts.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.model.Contact
import com.goodu.allo.data.repository.ContactRepository
import com.goodu.allo.data.repository.CallRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactDetailsViewModel @Inject constructor(
    private val contactRepository: ContactRepository,
    private val callRepository: CallRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _contact = MutableStateFlow<Contact?>(null)
    val contact: StateFlow<Contact?> = _contact

    private val _callLogs = MutableStateFlow<List<CallLog>>(emptyList())
    val callLogs: StateFlow<List<CallLog>> = _callLogs

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        val contactId = savedStateHandle.get<Long>("contactId") ?: -1L
        loadContact(contactId)
        loadCallHistory(contactId)
    }

    private fun loadContact(contactId: Long) {
        viewModelScope.launch {
            contactRepository.getContactById(contactId).collect { contact ->
                _contact.value = contact
                _isLoading.value = false
            }
        }
    }

    private fun loadCallHistory(contactId: Long) {
        viewModelScope.launch {
            // Assuming contact.phoneNumber is used to fetch call logs
            contact.value?.phoneNumber?.let { phoneNumber ->
                callRepository.getCallLogsByNumber(phoneNumber).collect { logs ->
                    _callLogs.value = logs
                }
            }
        }
    }

    fun toggleFavorite() {
        _contact.value?.let { currentContact ->
            viewModelScope.launch {
                contactRepository.toggleFavorite(currentContact)
            }
        }
    }

    fun blockContact() {
        _contact.value?.let { currentContact ->
            viewModelScope.launch {
                contactRepository.updateBlockStatus(currentContact.id, true)
                loadContact(currentContact.id)
            }
        }
    }

    fun unblockContact() {
        _contact.value?.let { currentContact ->
            viewModelScope.launch {
                contactRepository.updateBlockStatus(currentContact.id, false)
                loadContact(currentContact.id)
            }
        }
    }

    fun deleteContact() {
        _contact.value?.let { currentContact ->
            viewModelScope.launch {
                contactRepository.deleteContact(currentContact)
            }
        }
    }
}