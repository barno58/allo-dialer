package com.goodu.allo.features.call.incoming

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.goodu.allo.R
import com.goodu.allo.ui.components.CallControls

@Composable
fun IncomingCallScreen(
    phoneNumber: String,
    viewModel: IncomingCallViewModel = hiltViewModel()
) {
    val contact by viewModel.contact.collectAsState()
    val callState by viewModel.callState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(phoneNumber) {
        viewModel.loadContact(phoneNumber)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Contact Photo as Full Screen Background
        contact?.photoUri?.let { uri ->
            if (uri.isNotBlank()) {
                Image(
                    painter = rememberAsyncImagePainter(
                        ImageRequest.Builder(context)
                            .data(uri)
                            .crossfade(true)
                            .build()
                    ),
                    contentDescription = "Contact Photo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        } ?: run {
            // Default background if no photo
            Image(
                painter = painterResource(id = R.drawable.default_call_background),
                contentDescription = "Default Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // Call Controls
        CallControls(
            modifier = Modifier.align(Alignment.BottomCenter),
            callerName = contact?.name ?: phoneNumber,
            callState = callState,
            onAnswer = viewModel::answerCall,
            onReject = viewModel::rejectCall,
            backgroundColor = Color.Transparent
        )
    }
}