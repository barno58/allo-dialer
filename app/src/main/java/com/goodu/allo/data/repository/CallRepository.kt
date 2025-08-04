package com.goodu.allo.data.repository

import com.goodu.allo.data.datasource.CallDataSource
import com.goodu.allo.data.model.CallLog
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CallRepository @Inject constructor(
    private val callDataSource: CallDataSource
) {
    suspend fun saveCall(callLog: CallLog) {
        callDataSource.saveCallLog(callLog)
    }

    fun getAllCalls(): Flow<List<CallLog>> {
        return callDataSource.getAllCallLogs()
    }

    fun getCallsByNumber(phoneNumber: String): Flow<List<CallLog>> {
        return callDataSource.getCallLogsByNumber(phoneNumber)
    }

    suspend fun deleteCall(callLog: CallLog) {
        callDataSource.deleteCallLog(callLog)
    }

    suspend fun clearAllCalls() {
        // Note: You might want to add this function to CallDataSource first
        getAllCalls().collect { calls ->
            calls.forEach { callDataSource.deleteCallLog(it) }
        }
    }
}