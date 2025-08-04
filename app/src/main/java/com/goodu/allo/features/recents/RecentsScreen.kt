package com.goodu.allo.features.recents

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.goodu.allo.R
import com.goodu.allo.data.model.CallLog
import com.goodu.allo.ui.components.*
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecentsScreen(
    navController: NavController,
    viewModel: RecentsViewModel = hiltViewModel()
) {
    val callLogs by viewModel.callLogs.collectAsState()
    val filterType by viewModel.filterType.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val selectedLogs by viewModel.selectedLogs.collectAsState()
    val isSelectionMode = selectedLogs.isNotEmpty()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Call History") },
                actions = {
                    if (isSelectionMode) {
                        IconButton(onClick = { viewModel.deleteSelected() }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Selected")
                        }
                        IconButton(onClick = { viewModel.clearSelection() }) {
                            Icon(Icons.Default.Close, contentDescription = "Clear Selection")
                        }
                    } else {
                        FilterMenu(
                            currentFilter = filterType,
                            onFilterSelected = viewModel::setFilter
                        )
                        IconButton(onClick = { viewModel.deleteAll() }) {
                            Icon(Icons.Default.DeleteSweep, contentDescription = "Delete All")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(padding)) {

            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (callLogs.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.History,
                    message = "No call history found"
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(callLogs) { callLog ->
                        CallLogItem(
                            callLog = callLog,
                            isSelected = selectedLogs.contains(callLog),
                            onCallClick = {
                                if (isSelectionMode) {
                                    viewModel.toggleSelection(callLog)
                                } else {
                                    navController.navigate("outgoing_call/${callLog.phoneNumber}")
                                }
                            },
                            onLongClick = { viewModel.toggleSelection(callLog) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CallLogItem(
    callLog: CallLog,
    isSelected: Boolean,
    onCallClick: () -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
    } else {
        MaterialTheme.colorScheme.surface
    }

    Card(
        modifier = modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clickable(
                onClick = onCallClick,
                onLongClick = onLongClick
            ),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Call Type Icon
            Icon(
                imageVector = when (callLog.callType) {
                    CallLog.CallType.INCOMING -> Icons.Default.CallReceived
                    CallLog.CallType.OUTGOING -> Icons.Default.CallMade
                    CallLog.CallType.MISSED -> Icons.Default.CallMissed
                    else -> Icons.Default.Call
                },
                contentDescription = "Call Type",
                tint = when (callLog.callType) {
                    CallLog.CallType.MISSED -> Color.Red
                    CallLog.CallType.INCOMING -> Color.Green
                    else -> MaterialTheme.colorScheme.primary
                },
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Contact Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = callLog.contactName ?: callLog.phoneNumber,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = formatCallDate(callLog.date),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            // Call Duration
            Text(
                text = formatCallDuration(callLog.duration),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
            )

            // Call Button
            IconButton(
                onClick = { onCallClick() },
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    Icons.Default.Call,
                    contentDescription = "Call Back",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun FilterMenu(
    currentFilter: RecentsViewModel.CallFilterType,
    onFilterSelected: (RecentsViewModel.CallFilterType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(Icons.Default.FilterList, contentDescription = "Filter")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            RecentsViewModel.CallFilterType.values().forEach { filter ->
                DropdownMenuItem(
                    text = { Text(filter.name) },
                    onClick = {
                        onFilterSelected(filter)
                        expanded = false
                    },
                    trailingIcon = {
                        if (currentFilter == filter) {
                            Icon(Icons.Default.Check, contentDescription = "Selected")
                        }
                    }
                )
            }
        }
    }
}

private fun formatCallDate(timestamp: Long): String {
    val date = Date(timestamp)
    return SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(date)
}

private fun formatCallDuration(duration: Long): String {
    return if (duration <= 0) "--:--"
    else String.format("%02d:%02d", duration / 60, duration % 60)
}