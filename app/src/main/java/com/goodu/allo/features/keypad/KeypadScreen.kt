package com.goodu.allo.features.keypad

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.goodu.allo.R
import com.goodu.allo.ui.components.DialButton
import com.goodu.allo.ui.theme.AppTheme

@Composable
fun KeypadScreen(
    navController: NavController,
    viewModel: KeypadViewModel = hiltViewModel()
) {
    val phoneNumber by viewModel.phoneNumber.collectAsState()
    val contactName by viewModel.contactName.collectAsState()
    val isDeleteEnabled by viewModel.isDeleteEnabled.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Number Display Section
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Contact Name (if available)
            contactName?.let { name ->
                Text(
                    text = name,
                    style = MaterialTheme.typography.headlineSmall,
                    color = AppTheme.colors.primary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // Phone Number Display
            Text(
                text = phoneNumber.ifEmpty { "Enter number" },
                style = MaterialTheme.typography.displayMedium,
                color = if (phoneNumber.isEmpty()) Color.Gray else Color.Black,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                thickness = 1.dp,
                color = AppTheme.colors.primary.copy(alpha = 0.2f)
            )
        }

        // Keypad Grid
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Row 1: 1 2 3
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DialButton(number = "1", letters = "")
                DialButton(number = "2", letters = "ABC")
                DialButton(number = "3", letters = "DEF")
            }

            // Row 2: 4 5 6
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DialButton(number = "4", letters = "GHI")
                DialButton(number = "5", letters = "JKL")
                DialButton(number = "6", letters = "MNO")
            }

            // Row 3: 7 8 9
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DialButton(number = "7", letters = "PQRS")
                DialButton(number = "8", letters = "TUV")
                DialButton(number = "9", letters = "WXYZ")
            }

            // Row 4: * 0 #
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DialButton(number = "*", letters = "")
                DialButton(number = "0", letters = "+")
                DialButton(number = "#", letters = "")
            }

            // Row 5: Call and Delete Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Call Button
                IconButton(
                    onClick = {
                        if (phoneNumber.isNotEmpty()) {
                            navController.navigate("outgoing_call/$phoneNumber")
                        }
                    },
                    modifier = Modifier
                        .size(72.dp)
                        .background(AppTheme.colors.primary, CircleShape),
                    enabled = phoneNumber.isNotEmpty()
                ) {
                    Icon(
                        Icons.Default.Call,
                        contentDescription = "Call",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                // Delete Button
                IconButton(
                    onClick = { viewModel.deleteLastChar() },
                    modifier = Modifier.size(72.dp),
                    enabled = isDeleteEnabled
                ) {
                    Icon(
                        Icons.Default.Backspace,
                        contentDescription = "Delete",
                        tint = if (isDeleteEnabled) AppTheme.colors.primary else Color.Gray,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DialButton(
    number: String,
    letters: String,
    viewModel: KeypadViewModel = hiltViewModel()
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        IconButton(
            onClick = { viewModel.appendNumber(number[0]) },
            modifier = Modifier.size(72.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.displaySmall,
                    fontSize = 32.sp
                )
                if (letters.isNotEmpty()) {
                    Text(
                        text = letters,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp,
                        color = AppTheme.colors.primary
                    )
                }
            }
        }
    }
}