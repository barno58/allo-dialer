package com.goodu.allo.data.datasource

import com.goodu.allo.data.model.Contact
import kotlinx.coroutines.flow.Flow

interface ContactDataSource {
    suspend fun saveContact(contact: Contact)
    fun getAllContacts(): Flow<List<Contact>>
    fun getContactById(id: Long): Flow<Contact?>
    fun searchContacts(query: String): Flow<List<Contact>>
    suspend fun deleteContact(contact: Contact)
    suspend fun updateContact(contact: Contact)
}

class ContactDataSourceImpl(
    private val contactDao: com.goodu.allo.data.db.dao.ContactDao
) : ContactDataSource {

    override suspend fun saveContact(contact: Contact) {
        contactDao.insert(contact)
    }

    override fun getAllContacts(): Flow<List<Contact>> {
        return contactDao.getAllContacts()
    }

    override fun getContactById(id: Long): Flow<Contact?> {
        return contactDao.getContactById(id)
    }

    override fun searchContacts(query: String): Flow<List<Contact>> {
        return contactDao.searchContacts("%$query%")
    }

    override suspend fun deleteContact(contact: Contact) {
        contactDao.delete(contact)
    }

    override suspend fun updateContact(contact: Contact) {
        contactDao.update(contact)
    }
}