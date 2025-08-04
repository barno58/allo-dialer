package com.goodu.allo.data.repository

import com.goodu.allo.data.datasource.ContactDataSource
import com.goodu.allo.data.model.Contact
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ContactRepository @Inject constructor(
    private val contactDataSource: ContactDataSource
) {
    suspend fun saveContact(contact: Contact): Long {
        return if (contact.id == 0L) {
            contactDataSource.saveContact(contact)
            // Note: You might need to modify saveContact in ContactDataSource to return ID
            contact.id
        } else {
            contactDataSource.updateContact(contact)
            contact.id
        }
    }

    fun getAllContacts(): Flow<List<Contact>> {
        return contactDataSource.getAllContacts()
    }

    fun getContactById(id: Long): Flow<Contact?> {
        return contactDataSource.getContactById(id)
    }

    fun searchContacts(query: String): Flow<List<Contact>> {
        return contactDataSource.searchContacts(query)
    }

    suspend fun deleteContact(contact: Contact) {
        contactDataSource.deleteContact(contact)
    }

    suspend fun toggleFavorite(contact: Contact) {
        val updatedContact = contact.copy(isFavorite = !contact.isFavorite)
        contactDataSource.updateContact(updatedContact)
    }

    suspend fun blockContact(contact: Contact) {
        val updatedContact = contact.copy(isBlocked = true)
        contactDataSource.updateContact(updatedContact)
    }

    suspend fun unblockContact(contact: Contact) {
        val updatedContact = contact.copy(isBlocked = false)
        contactDataSource.updateContact(updatedContact)
    }
}