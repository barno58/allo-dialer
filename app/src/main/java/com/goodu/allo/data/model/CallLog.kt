package com.goodu.allo.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

@Entity(tableName = "call_logs")
data class CallLog(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val phoneNumber: String,
    val contactName: String?,
    val callType: CallType,
    val date: Date,
    val duration: Long, // in seconds
    val isSynced: Boolean = false
) {
    enum class CallType {
        INCOMING,
        OUTGOING,
        MISSED,
        REJECTED,
        BLOCKED
    }
}