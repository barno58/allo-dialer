package com.goodu.allo.features.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.goodu.allo.R
import com.goodu.allo.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val themeMode by viewModel.themeMode.collectAsState()
    val language by viewModel.language.collectAsState()
    val notificationEnabled by viewModel.notificationEnabled.collectAsState()
    val vibrationEnabled by viewModel.vibrationEnabled.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.settings_title)) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Theme Section
            SettingsSection(title = stringResource(R.string.theme_settings)) {
                ThemeSelectionCard(
                    currentTheme = themeMode,
                    onThemeSelected = viewModel::setTheme
                )
            }

            // Language Section
            SettingsSection(title = stringResource(R.string.language_settings)) {
                LanguageSelectionCard(
                    currentLanguage = language,
                    onLanguageSelected = viewModel::setLanguage,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Notification Section
            SettingsSection(title = stringResource(R.string.notification_settings)) {
                SettingsSwitchItem(
                    icon = Icons.Default.Notifications,
                    title = stringResource(R.string.enable_notifications),
                    isChecked = notificationEnabled,
                    onCheckedChange = viewModel::toggleNotifications
                )

                SettingsSwitchItem(
                    icon = Icons.Default.Vibration,
                    title = stringResource(R.string.enable_vibration),
                    isChecked = vibrationEnabled,
                    onCheckedChange = viewModel::toggleVibration,
                    enabled = notificationEnabled
                )
            }

            // App Info Section
            SettingsSection(title = stringResource(R.string.app_info)) {
                SettingsItem(
                    icon = Icons.Default.Info,
                    title = stringResource(R.string.version),
                    value = "1.0.0"
                )
                SettingsItem(
                    icon = Icons.Default.PrivacyTip,
                    title = stringResource(R.string.privacy_policy),
                    onClick = { /* Open privacy policy */ }
                )
                SettingsItem(
                    icon = Icons.Default.Description,
                    title = stringResource(R.string.terms_of_service),
                    onClick = { /* Open terms */ }
                )
            }
        }
    }
}

@Composable
private fun ThemeSelectionCard(
    currentTheme: Int,
    onThemeSelected: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.select_theme),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ThemeOption(
                    title = stringResource(R.string.light_theme),
                    selected = currentTheme == 0,
                    onClick = { onThemeSelected(0) }
                )

                ThemeOption(
                    title = stringResource(R.string.dark_theme),
                    selected = currentTheme == 1,
                    onClick = { onThemeSelected(1) }
                )

                ThemeOption(
                    title = stringResource(R.string.system_theme),
                    selected = currentTheme == 2,
                    onClick = { onThemeSelected(2) }
                )
            }
        }
    }
}

@Composable
private fun ThemeOption(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.primary
            )
        )
        Text(text = title, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun LanguageSelectionCard(
    currentLanguage: String,
    onLanguageSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.select_language),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            LanguageOption(
                code = "en",
                name = "English",
                selected = currentLanguage == "en",
                onClick = { onLanguageSelected("en") }
            )

            LanguageOption(
                code = "ar",
                name = "العربية",
                selected = currentLanguage == "ar",
                onClick = { onLanguageSelected("ar") }
            )
        }
    }
}

@Composable
private fun LanguageOption(
    code: String,
    name: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = MaterialTheme.colorScheme.primary
            )
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = name, style = MaterialTheme.typography.bodyLarge)
    }
}