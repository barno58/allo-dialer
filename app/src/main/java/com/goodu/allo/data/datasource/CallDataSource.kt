package com.goodu.allo.data.datasource

import com.goodu.allo.data.model.CallLog
import kotlinx.coroutines.flow.Flow

interface CallDataSource {
    suspend fun saveCallLog(callLog: CallLog)
    fun getAllCallLogs(): Flow<List<CallLog>>
    fun getCallLogsByNumber(phoneNumber: String): Flow<List<CallLog>>
    suspend fun deleteCallLog(callLog: CallLog)
}

class CallDataSourceImpl(
    private val callDao: com.goodu.allo.data.db.dao.CallDao
) : CallDataSource {

    override suspend fun saveCallLog(callLog: CallLog) {
        callDao.insert(callLog)
    }

    override fun getAllCallLogs(): Flow<List<CallLog>> {
        return callDao.getAllCallLogs()
    }

    override fun getCallLogsByNumber(phoneNumber: String): Flow<List<CallLog>> {
        return callDao.getCallLogsByNumber(phoneNumber)
    }

    override suspend fun deleteCallLog(callLog: CallLog) {
        callDao.delete(callLog)
    }
}