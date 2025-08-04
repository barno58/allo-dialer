package com.goodu.allo.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.goodu.allo.data.model.CallLog

@Composable
fun CallLogItem(
    callLog: CallLog,
    onCallClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clickable(onClick = onCallClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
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

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = callLog.contactName ?: callLog.phoneNumber,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${callLog.date.formatToDate()} • ${callLog.duration.formatToDuration()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            IconButton(
                onClick = onCallClick,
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

private fun Long.formatToDate(): String {
    // TODO: Implement date formatting
    return "Jan 1, 12:00 PM"
}

private fun Long.formatToDuration(): String {
    return if (this <= 0) "--:--"
    else String.format("%02d:%02d", this / 60, this % 60)
}