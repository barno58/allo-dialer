package com.goodu.allo.navigation

sealed class Screen(val route: String) {
    object Keypad : Screen("keypad")
    object Recents : Screen("recents")
    object Contacts : Screen("contacts")
    object Settings : Screen("settings")

    // شاشات فرعية
    object ContactDetails : Screen("contacts/{contactId}") {
        fun createRoute(contactId: Long) = "contacts/$contactId"
    }

    object EditContact : Screen("edit_contact/{contactId}") {
        fun createRoute(contactId: Long) = "edit_contact/$contactId"
    }

    object OutgoingCall : Screen("outgoing_call/{phoneNumber}") {
        fun createRoute(phoneNumber: String) = "outgoing_call/$phoneNumber"
    }

    object ThemeSettings : Screen("settings/theme")
    object LanguageSettings : Screen("settings/language")
}