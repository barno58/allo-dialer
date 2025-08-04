package com.goodu.allo.features.contacts.edit

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.goodu.allo.R
import com.goodu.allo.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditContactScreen(
    navController: NavController,
    viewModel: EditContactViewModel = hiltViewModel()
) {
    val contact by viewModel.editedContact.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val saveSuccess by viewModel.saveSuccess.collectAsState()
    val context = LocalContext.current

    var showImagePicker by remember { mutableStateOf(false) }
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.toString()?.let { viewModel.updatePhotoUri(it) }
    }

    LaunchedEffect(saveSuccess) {
        if (saveSuccess) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (contact.id == 0L) "Add Contact" else "Edit Contact") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.saveContact() },
                        enabled = viewModel.hasChanges()
                    ) {
                        Icon(Icons.Default.Done, contentDescription = "Save")
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Profile Picture Section
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .clickable { showImagePicker = true },
                        contentAlignment = Alignment.Center
                    ) {
                        contact.photoUri?.takeIf { it.isNotBlank() }?.let { uri ->
                            Image(
                                painter = rememberAsyncImagePainter(
                                    ImageRequest.Builder(context)
                                        .data(uri)
                                        .crossfade(true)
                                        .build()
                                ),
                                contentDescription = "Profile Picture",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } ?: Icon(
                            Icons.Default.Person,
                            contentDescription = "Add Photo",
                            modifier = Modifier.size(60.dp),
                            tint = Color.Gray
                        )

                        Icon(
                            Icons.Default.CameraAlt,
                            contentDescription = "Change Photo",
                            modifier = Modifier
                                .size(32.dp)
                                .align(Alignment.BottomEnd),
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Contact Details Form
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    OutlinedTextField(
                        value = contact.name,
                        onValueChange = viewModel::updateName,
                        label = { Text("Name") },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = {
                            Icon(Icons.Default.Person, contentDescription = "Name")
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = contact.phoneNumber,
                        onValueChange = viewModel::updatePhoneNumber,
                        label = { Text("Phone Number") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardType = KeyboardType.Phone,
                        leadingIcon = {
                            Icon(Icons.Default.Phone, contentDescription = "Phone")
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = contact.email ?: "",
                        onValueChange = viewModel::updateEmail,
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardType = KeyboardType.Email,
                        leadingIcon = {
                            Icon(Icons.Default.Email, contentDescription = "Email")
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = contact.notes ?: "",
                        onValueChange = viewModel::updateNotes,
                        label = { Text("Notes") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        leadingIcon = {
                            Icon(Icons.Default.Notes, contentDescription = "Notes")
                        }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Toggle Options
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ToggleButton(
                            icon = if (contact.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            label = "Favorite",
                            isActive = contact.isFavorite,
                            onToggle = viewModel::toggleFavorite
                        )

                        ToggleButton(
                            icon = if (contact.isBlocked) Icons.Default.Block else Icons.Default.Person,
                            label = if (contact.isBlocked) "Blocked" else "Block",
                            isActive = contact.isBlocked,
                            onToggle = viewModel::toggleBlocked
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    if (showImagePicker) {
        imagePicker.launch("image/*")
    }
}

@Composable
private fun ToggleButton(
    icon: ImageVector,
    label: String,
    isActive: Boolean,
    onToggle: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
            onClick = onToggle,
            modifier = Modifier.size(64.dp)
        ) {
            Icon(
                icon,
                contentDescription = label,
                tint = if (isActive) Color.Red else Color.Gray,
                modifier = Modifier.size(32.dp)
            )
        }
        Text(label, color = if (isActive) Color.Red else Color.Gray)
    }
}