package com.goodu.allo.features.contacts.edit

import androidx.lifecycle.SavedStateHandle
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
class EditContactViewModel @Inject constructor(
    private val contactRepository: ContactRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _contactId = savedStateHandle.get<Long>("contactId") ?: -1L
    private val _originalContact = MutableStateFlow<Contact?>(null)
    private val _editedContact = MutableStateFlow(Contact())
    val editedContact: StateFlow<Contact> = _editedContact

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess

    init {
        loadContact()
    }

    private fun loadContact() {
        if (_contactId == -1L) {
            _isLoading.value = false
            return
        }

        viewModelScope.launch {
            contactRepository.getContactById(_contactId).collect { contact ->
                contact?.let {
                    _originalContact.value = it
                    _editedContact.value = it.copy()
                }
                _isLoading.value = false
            }
        }
    }

    fun updateName(name: String) {
        _editedContact.value = _editedContact.value.copy(name = name)
    }

    fun updatePhoneNumber(phoneNumber: String) {
        _editedContact.value = _editedContact.value.copy(phoneNumber = phoneNumber)
    }

    fun updateEmail(email: String) {
        _editedContact.value = _editedContact.value.copy(email = email)
    }

    fun updatePhotoUri(photoUri: String) {
        _editedContact.value = _editedContact.value.copy(photoUri = photoUri)
    }

    fun toggleFavorite() {
        _editedContact.value = _editedContact.value.copy(
            isFavorite = !_editedContact.value.isFavorite
        )
    }

    fun toggleBlocked() {
        _editedContact.value = _editedContact.value.copy(
            isBlocked = !_editedContact.value.isBlocked
        )
    }

    fun updateNotes(notes: String) {
        _editedContact.value = _editedContact.value.copy(notes = notes)
    }

    fun saveContact() {
        viewModelScope.launch {
            try {
                if (_contactId == -1L) {
                    contactRepository.saveContact(_editedContact.value)
                } else {
                    contactRepository.updateContact(_editedContact.value)
                }
                _saveSuccess.value = true
            } catch (e: Exception) {
                // Handle error (could add error state)
            }
        }
    }

    fun hasChanges(): Boolean {
        return _originalContact.value != _editedContact.value
    }
}