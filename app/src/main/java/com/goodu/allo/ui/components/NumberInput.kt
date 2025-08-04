package com.goodu.allo.ui.components

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumberInput(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Enter number",
    onCallClick: () -> Unit = {}
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = { Text(placeholder) },
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = { onCallClick() }
        ),
        leadingIcon = {
            IconButton(onClick = { /* TODO: Handle paste */ }) {
                Icon(Icons.Default.ContentPaste, contentDescription = "Paste")
            }
        },
        trailingIcon = {
            Row {
                IconButton(onClick = { /* TODO: Handle clear */ }) {
                    Icon(Icons.Default.Close, contentDescription = "Clear")
                }
                IconButton(
                    onClick = onCallClick,
                    enabled = value.text.isNotEmpty()
                ) {
                    Icon(
                        Icons.Default.Call,
                        contentDescription = "Call",
                        tint = if (value.text.isNotEmpty()) MaterialTheme.colorScheme.primary
                        else Color.Gray.copy(alpha = 0.5f)
                    )
                }
            }
        },
        shape = MaterialTheme.shapes.extraLarge
    )
}