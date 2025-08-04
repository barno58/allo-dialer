package com.goodu.allo.features.recents

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.goodu.allo.data.model.CallLog
import com.goodu.allo.data.repository.CallRepository
import com.goodu.allo.data.repository.ContactRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecentsViewModel @Inject constructor(
    private val callRepository: CallRepository,
    private val contactRepository: ContactRepository
) : ViewModel() {

    private val _callLogs = MutableStateFlow<List<CallLog>>(emptyList())
    val callLogs: StateFlow<List<CallLog>> = _callLogs

    private val _filterType = MutableStateFlow(CallFilterType.ALL)
    val filterType: StateFlow<CallFilterType> = _filterType

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _selectedLogs = MutableStateFlow<Set<CallLog>>(emptySet())
    val selectedLogs: StateFlow<Set<CallLog>> = _selectedLogs

    init {
        loadCallLogs()
    }

    fun loadCallLogs() {
        _isLoading.value = true
        viewModelScope.launch {
            callRepository.getAllCalls()
                .combine(_filterType) { logs, filter ->
                    when (filter) {
                        CallFilterType.ALL -> logs
                        CallFilterType.MISSED -> logs.filter { it.callType == CallLog.CallType.MISSED }
                        CallFilterType.OUTGOING -> logs.filter { it.callType == CallLog.CallType.OUTGOING }
                        CallFilterType.INCOMING -> logs.filter { it.callType == CallLog.CallType.INCOMING }
                    }.sortedByDescending { it.date }
                }
                .collect { logs ->
                    _callLogs.value = logs
                    _isLoading.value = false
                }
        }
    }

    fun setFilter(filter: CallFilterType) {
        _filterType.value = filter
    }

    fun toggleSelection(callLog: CallLog) {
        _selectedLogs.value = if (_selectedLogs.value.contains(callLog)) {
            _selectedLogs.value - callLog
        } else {
            _selectedLogs.value + callLog
        }
    }

    fun clearSelection() {
        _selectedLogs.value = emptySet()
    }

    fun deleteSelected() {
        viewModelScope.launch {
            callRepository.deleteCallLogs(_selectedLogs.value.toList())
            _selectedLogs.value = emptySet()
        }
    }

    fun deleteAll() {
        viewModelScope.launch {
            callRepository.clearAllCalls()
        }
    }

    enum class CallFilterType {
        ALL, MISSED, OUTGOING, INCOMING
    }
}