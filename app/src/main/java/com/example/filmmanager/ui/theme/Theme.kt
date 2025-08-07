package com.example.filmmanager.ui.theme

import android.app.Activity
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
    primary = Color(0xFF34363F),
    secondary = Color(0xFFB2B1B1),
    tertiary = Color(0xFFFFE0C5),
    background = Color(0xFF090D15),
    surface = Color(0xFF9EA7A9),
    primaryContainer = Color(0xFF0054A1),
    onPrimary = Color(0xFFFFFFFF),
    onSecondary = Color(0xFFFFFFFF),
    onBackground = Color(0xFFFFFFFF),
    onSurface = Color(0xFFFFFFFF),
    inverseSurface = Color(0xFF3A3B41),
    inverseOnSurface = Color(0xFF232323)

)

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    secondary = GoldenGreyDark,
    background = White,
    surface = BlueLight,
    onPrimary = White,
    onSecondary = ObsidianBlack,
    onBackground = ObsidianBlack,
    onSurface = ObsidianBlack,
    inverseSurface = Grey,
    inverseOnSurface = DarkGrey
)

@Composable
fun FilmManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}