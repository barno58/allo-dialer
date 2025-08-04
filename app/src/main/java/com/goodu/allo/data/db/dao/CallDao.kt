package com.goodu.allo.data.db.dao

import androidx.room.*
import com.goodu.allo.data.model.CallLog
import kotlinx.coroutines.flow.Flow

@Dao
interface CallDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(callLog: CallLog)

    @Update
    suspend fun update(callLog: CallLog)

    @Delete
    suspend fun delete(callLog: CallLog)

    @Query("SELECT * FROM call_logs ORDER BY date DESC")
    fun getAllCallLogs(): Flow<List<CallLog>>

    @Query("SELECT * FROM call_logs WHERE phoneNumber = :phoneNumber ORDER BY date DESC")
    fun getCallLogsByNumber(phoneNumber: String): Flow<List<CallLog>>

    @Query("SELECT * FROM call_logs WHERE callType = 'MISSED' ORDER BY date DESC LIMIT 10")
    fun getRecentMissedCalls(): Flow<List<CallLog>>

    @Query("SELECT * FROM call_logs WHERE date >= :startDate AND date <= :endDate ORDER BY date DESC")
    fun getCallsBetweenDates(startDate: Long, endDate: Long): Flow<List<CallLog>>

    @Query("DELETE FROM call_logs WHERE isSynced = 1")
    suspend fun deleteSyncedCalls()

    @Query("SELECT COUNT(*) FROM call_logs WHERE callType = 'MISSED' AND isSynced = 0")
    fun getUnsyncedMissedCallsCount(): Flow<Int>
}