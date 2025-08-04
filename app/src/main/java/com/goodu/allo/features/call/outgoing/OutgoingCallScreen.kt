package com.goodu.allo.features.call.outgoing

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.goodu.allo.R
import com.goodu.allo.data.model.CallType
import com.goodu.allo.ui.components.CallControlButton

@Composable
fun OutgoingCallScreen(
    navController: NavController,
    callType: CallType = CallType.OUTGOING,
    phoneNumber: String,
    viewModel: OutgoingCallViewModel = hiltViewModel()
) {
    val contact by viewModel.contact.collectAsState()
    val callState by viewModel.callState.collectAsState()
    val isMuted by viewModel.isMuted.collectAsState()
    val isSpeakerOn by viewModel.isSpeakerOn.collectAsState()
    val callDuration by viewModel.callDuration.collectAsState()
    val isConferenceCall by viewModel.isConferenceCall.collectAsState()
    val context = LocalContext.current

    val formattedTime by derivedStateOf {
        val minutes = callDuration / 60
        val seconds = callDuration % 60
        String.format("%02d:%02d", minutes, seconds)
    }

    LaunchedEffect(phoneNumber) {
        viewModel.loadContact(phoneNumber)
        if (callType == CallType.OUTGOING) {
            viewModel.startCall()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Full-screen contact photo background
        contact?.photoUri?.takeIf { it.isNotBlank() }?.let { uri ->
            Image(
                painter = rememberAsyncImagePainter(
                    ImageRequest.Builder(context)
                        .data(uri)
                        .crossfade(true)
                        .build()
                ),
                contentDescription = "Contact Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } ?: Image(
            painter = painterResource(id = R.drawable.default_call_background),
            contentDescription = "Default Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Dark overlay for better readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        // Main content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top section with caller info
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Caller name and number
                Text(
                    text = contact?.name ?: phoneNumber,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = phoneNumber,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Call status and timer
                Text(
                    text = when (callType) {
                        CallType.OUTGOING -> when (callState) {
                            CallState.DIALING -> "Calling..."
                            CallState.ACTIVE -> "Ongoing call"
                            CallState.ENDED -> "Call ended"
                        }
                        CallType.ONGOING -> "Ongoing call"
                        else -> ""
                    },
                    color = Color.White,
                    fontSize = 20.sp
                )

                if (callState == CallState.ACTIVE || callType == CallType.ONGOING) {
                    Text(
                        text = formattedTime,
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                if (isConferenceCall) {
                    Text(
                        text = "Conference Call",
                        color = Color.Green,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            // Bottom section with call controls
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // First row: Add call, Message, Contacts
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CallControlButton(
                        icon = if (isConferenceCall) Icons.Default.Group else Icons.Default.AddCall,
                        label = if (isConferenceCall) "Conference" else "Add call",
                        onClick = { viewModel.addCall() }
                    )

                    CallControlButton(
                        icon = Icons.Default.Message,
                        label = "Message",
                        onClick = { viewModel.sendQuickMessage() }
                    )

                    CallControlButton(
                        icon = Icons.Default.Contacts,
                        label = "Contacts",
                        onClick = { /* TODO: Navigate to contacts */ }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Second row: Mute, End call, Speaker
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    CallControlButton(
                        icon = if (isMuted) Icons.Default.MicOff else Icons.Default.Mic,
                        label = if (isMuted) "Unmute" else "Mute",
                        onClick = { viewModel.toggleMute() }
                    )

                    CallControlButton(
                        icon = Icons.Default.CallEnd,
                        label = "End",
                        backgroundColor = Color.Red,
                        onClick = {
                            viewModel.endCall()
                            navController.popBackStack()
                        }
                    )

                    CallControlButton(
                        icon = if (isSpeakerOn) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                        label = if (isSpeakerOn) "Speaker" else "Speaker",
                        onClick = { viewModel.toggleSpeaker() }
                    )
                }
            }
        }
    }
}

@Composable
private fun CallControlButton(
    icon: ImageVector,
    label: String,
    backgroundColor: Color = Color.Transparent,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(64.dp)
                .background(backgroundColor, CircleShape)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }
        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}