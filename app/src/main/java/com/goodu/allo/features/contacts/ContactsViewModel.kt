package com.goodu.allo.features.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.model.Contact
import com.goodu.allo.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val contactRepository: ContactRepository
) : ViewModel() {

    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> = _contacts

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadContacts()
        setupSearch()
    }

    fun loadContacts() {
        viewModelScope.launch {
            _isLoading.value = true
            contactRepository.getAllContacts()
                .collect { contacts ->
                    _contacts.value = contacts
                    _isLoading.value = false
                }
        }
    }

    fun searchContacts(query: String) {
        _searchQuery.value = query
    }

    private fun setupSearch() {
        _searchQuery
            .debounce(300)
            .onEach { query ->
                if (query.isBlank()) {
                    loadContacts()
                } else {
                    _isLoading.value = true
                    contactRepository.searchContacts(query)
                        .collect { results ->
                            _contacts.value = results
                            _isLoading.value = false
                        }
                }
            }
            .launchIn(viewModelScope)
    }

    fun deleteContact(contact: Contact) {
        viewModelScope.launch {
            contactRepository.deleteContact(contact)
        }
    }

    fun toggleFavorite(contact: Contact) {
        viewModelScope.launch {
            contactRepository.toggleFavorite(contact)
        }
    }
}