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
import com.goodu.allo.data.model.Contact

@Composable
fun ContactItem(
    contact: Contact,
    onContactClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ListItem(
        headlineContent = {
            Text(
                text = contact.name,
                fontWeight = FontWeight.Bold
            )
        },
        supportingContent = {
            Text(contact.phoneNumber)
        },
        leadingContent = {
            ContactAvatar(contact = contact)
        },
        trailingContent = {
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (contact.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (contact.isFavorite) Color.Red else Color.Gray
                )
            }
        },
        modifier = modifier.clickable(onClick = onContactClick)
    )
}

@Composable
private fun ContactAvatar(contact: Contact) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        contact.photoUri?.let { uri ->
            // TODO: Load contact photo using Coil
            Icon(Icons.Default.Person, contentDescription = "Contact Photo")
        } ?: Text(
            text = contact.name.take(1).uppercase(),
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
    }
}