package com.goodu.allo.features.contacts.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.goodu.allo.R
import com.goodu.allo.data.model.CallLog
import com.goodu.allo.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(
    navController: NavController,
    viewModel: ContactDetailsViewModel = hiltViewModel()
) {
    val contact by viewModel.contact.collectAsState()
    val callLogs by viewModel.callLogs.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Contact Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleFavorite() }) {
                        Icon(
                            if (contact?.isFavorite == true) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (contact?.isFavorite == true) Color.Red else Color.Gray
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* TODO: Implement call */ },
                icon = { Icon(Icons.Default.Call, contentDescription = "Call") },
                text = { Text("Call") },
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (contact == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Contact not found", fontSize = 18.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                item {
                    ContactHeaderSection(contact = contact!!)
                }

                item {
                    ContactActionsSection(
                        contact = contact!!,
                        onMessageClick = { /* TODO */ },
                        onVideoCallClick = { /* TODO */ },
                        onEditClick = { navController.navigate("edit_contact/${contact!!.id}") }
                    )
                }

                item {
                    ContactInfoSection(contact = contact!!)
                }

                if (callLogs.isNotEmpty()) {
                    item {
                        SectionTitle(title = "Call History")
                        Spacer(modifier = Modifier.height(8.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Recent Calls",
                            modifier = Modifier.padding(horizontal = 16.dp),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    items(callLogs) { callLog ->
                        CallLogItem(
                            callLog = callLog,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                }

                if (showDeleteDialog) {
                    AlertDialog(
                        onDismissRequest = { showDeleteDialog = false },
                        title = { Text("Delete Contact") },
                        text = { Text("Are you sure you want to delete this contact?") },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    viewModel.deleteContact()
                                    navController.popBackStack()
                                }
                            ) {
                                Text("Delete", color = Color.Red)
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDeleteDialog = false }) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            }
        }
    }

    @Composable
    private fun ContactHeaderSection(contact: Contact) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val context = LocalContext.current

            contact.photoUri?.takeIf { it.isNotBlank() }?.let { uri ->
                Image(
                    painter = rememberAsyncImagePainter(
                        ImageRequest.Builder(context)
                            .data(uri)
                            .crossfade(true)
                            .build()
                    ),
                    contentDescription = "Contact Photo",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } ?: run {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = contact.name.take(1).uppercase(),
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = contact.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = contact.phoneNumber,
                fontSize = 16.sp,
                color = Color.Gray
            )
        }
    }

    @Composable
    private fun ContactActionsSection(
        contact: Contact,
        onMessageClick: () -> Unit,
        onVideoCallClick: () -> Unit,
        onEditClick: () -> Unit
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = onMessageClick,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        Icons.Default.Message,
                        contentDescription = "Message",
                        modifier = Modifier.size(32.dp)
                    )
                }
                Text("Message", fontSize = 12.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = onVideoCallClick,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        Icons.Default.VideoCall,
                        contentDescription = "Video Call",
                        modifier = Modifier.size(32.dp)
                    )
                }
                Text("Video", fontSize = 12.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Edit",
                        modifier = Modifier.size(32.dp)
                    )
                }
                Text("Edit", fontSize = 12.sp)
            }
        }
    }

    @Composable
    private fun ContactInfoSection(contact: Contact) {
        Column(modifier = Modifier.padding(16.dp)) {
            SectionTitle(title = "Information")

            InfoRow(label = "Phone", value = contact.phoneNumber)

            contact.email?.takeIf { it.isNotBlank() }?.let { email ->
                InfoRow(label = "Email", value = email)
            }

            contact.notes?.takeIf { it.isNotBlank() }?.let { notes ->
                Spacer(modifier = Modifier.height(8.dp))
                SectionTitle(title = "Notes")
                Text(
                    text = notes,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontSize = 14.sp
                )
            }
        }
    }

    @Composable
    private fun SectionTitle(title: String) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Divider(modifier = Modifier.padding(horizontal = 16.dp))
    }

    @Composable
    private fun InfoRow(label: String, value: String) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "$label:",
                modifier = Modifier.width(80.dp),
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Text(
                text = value,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )
        }
    }