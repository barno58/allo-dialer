package com.goodu.allo.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.goodu.allo.data.db.converters.DateConverter
import java.util.Date

@Entity(tableName = "contacts")
@TypeConverters(DateConverter::class)
data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val phoneNumber: String,
    val email: String? = null,
    val photoUri: String? = null,
    val isFavorite: Boolean = false,
    val createdAt: Date = Date(),
    val updatedAt: Date = Date(),
    val notes: String? = null,
    val ringtoneUri: String? = null,
    val isBlocked: Boolean = false
) {
    fun getDisplayName(): String {
        return if (name.isNotBlank()) name else phoneNumber
    }
}