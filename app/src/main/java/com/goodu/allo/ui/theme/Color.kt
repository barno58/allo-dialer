package com.goodu.allo.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val LightColors = lightColorScheme(
    primary = Color(0xFF4285F4), // Google Blue
    secondary = Color(0xFF34A853), // Google Green
    tertiary = Color(0xFFEA4335), // Google Red
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A),
    error = Color(0xFFEA4335),
)

val DarkColors = darkColorScheme(
    primary = Color(0xFF8AB4F8), // Light Google Blue
    secondary = Color(0xFF81C995), // Light Google Green
    tertiary = Color(0xFFF28B82), // Light Google Red
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color(0xFFFFFFFF),
    onSurface = Color(0xFFFFFFFF),
    error = Color(0xFFF28B82),
)

val CallGreen = Color(0xFF00C853)
val CallRed = Color(0xFFD50000)
val MissedCallRed = Color(0xFFEA4335)