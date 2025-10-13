package com.example.archive_v2.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext


private val DarkColorScheme = darkColorScheme(
    primary = BluePrimary,
    secondary = BlueSecondary,
    background = LightGrayBackground,   // фон приложения
    surface = White,                    // фон карточек
    surfaceVariant = LightGrayBackground, // фон секций/страниц
    surfaceTint = Color.Unspecified,    // без тонального оверлея
    onPrimary = White,
    onBackground = DarkText,
    onSurface = DarkText,
    onSurfaceVariant = DarkText,
    outline = BorderGray
)

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,
    secondary = BlueSecondary,
    background = LightGrayBackground,     // фон приложения
    surface = White,                      // фон карточек
    surfaceVariant = LightGrayBackground, // фон секций/страниц
    surfaceTint = Color.Unspecified,
    onPrimary = White,
    onBackground = DarkText,
    onSurface = DarkText,
    onSurfaceVariant = DarkText,
    outline = BorderGray
)

@Composable
fun Archive_v2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}