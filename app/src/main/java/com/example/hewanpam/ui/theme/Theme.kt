package com.example.hewanpam.ui.theme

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

@Composable
fun HewanPAMTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    // 🔒 DIKUNCI SESUAI SRS 4.1.8
    val colorScheme = lightColorScheme(
        primary = BluePrimary,
        secondary = BluePrimary,
        background = White,
        surface = White,
        error = ErrorRed,
        onPrimary = White,
        onBackground = Color.Black,
        onSurface = Color.Black,
        onError = White
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // TETAP: satu jenis font
        content = content
    )
}
