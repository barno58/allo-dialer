package com.goodu.allo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

private val LocalAlloColors = staticCompositionLocalOf { LightColors }

@Composable
fun AlloTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeMode: Int = 2, // 0=light, 1=dark, 2=system
    content: @Composable () -> Unit
) {
    val dynamicDarkTheme = when (themeMode) {
        0 -> false
        1 -> true
        else -> darkTheme
    }

    val colors = if (dynamicDarkTheme) DarkColors else LightColors

    CompositionLocalProvider(LocalAlloColors provides colors) {
        MaterialTheme(
            colorScheme = colors,
            typography = AlloTypography,
            shapes = AlloShapes,
            content = content
        )
    }
}

object AlloTheme {
    val colors: ColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalAlloColors.current
}
