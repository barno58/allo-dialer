package com.goodu.allo.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.goodu.allo.features.contacts.ContactsScreen
import com.goodu.allo.features.contacts.details.ContactDetailsScreen
import com.goodu.allo.features.contacts.edit.EditContactScreen
import com.goodu.allo.features.keypad.KeypadScreen
import com.goodu.allo.features.recents.RecentsScreen
import com.goodu.allo.features.settings.SettingsScreen
import com.goodu.allo.features.settings.language.LanguageScreen
import com.goodu.allo.features.settings.theme.ThemeScreen

@Composable
fun MainNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Keypad.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // شاشة لوحة المفاتيح
        composable(Screen.Keypad.route) {
            KeypadScreen(navController)
        }

        // شاشة سجل المكالمات
        composable(Screen.Recents.route) {
            RecentsScreen(navController)
        }

        // شاشة جهات الاتصال
        composable(Screen.Contacts.route) {
            ContactsScreen(navController)
        }

        // شاشة تفاصيل جهة الاتصال
        composable(
            route = Screen.ContactDetails.route,
            arguments = listOf(navArgument("contactId") { type = NavType.LongType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: -1L
            ContactDetailsScreen(navController, contactId)
        }

        // شاشة تعديل جهة الاتصال
        composable(
            route = Screen.EditContact.route,
            arguments = listOf(navArgument("contactId") { type = NavType.LongType })
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getLong("contactId") ?: -1L
            EditContactScreen(navController, contactId)
        }

        // شاشة المكالمة الصادرة
        composable(
            route = Screen.OutgoingCall.route,
            arguments = listOf(navArgument("phoneNumber") { type = NavType.StringType })
        ) { backStackEntry ->
            val phoneNumber = backStackEntry.arguments?.getString("phoneNumber") ?: ""
            OutgoingCallScreen(navController, phoneNumber)
        }

        // شاشة الإعدادات
        composable(Screen.Settings.route) {
            SettingsScreen(navController)
        }

        // شاشة إعدادات السمة
        composable(Screen.ThemeSettings.route) {
            ThemeScreen(navController)
        }

        // شاشة إعدادات اللغة
        composable(Screen.LanguageSettings.route) {
            LanguageScreen(navController)
        }
    }
}