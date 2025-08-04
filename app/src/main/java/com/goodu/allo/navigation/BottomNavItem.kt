package com.goodu.allo.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.goodu.allo.R

sealed class BottomNavItem(
    val route: String,
    val titleResId: Int,
    val icon: ImageVector
) {
    object Keypad : BottomNavItem(
        route = Screen.Keypad.route,
        titleResId = R.string.keypad_title,
        icon = Icons.Default.Dialpad
    )

    object Recents : BottomNavItem(
        route = Screen.Recents.route,
        titleResId = R.string.recents_title,
        icon = Icons.Default.History
    )

    object Contacts : BottomNavItem(
        route = Screen.Contacts.route,
        titleResId = R.string.contacts_title,
        icon = Icons.Default.Contacts
    )

    object Settings : BottomNavItem(
        route = Screen.Settings.route,
        titleResId = R.string.settings_title,
        icon = Icons.Default.Settings
    )
}