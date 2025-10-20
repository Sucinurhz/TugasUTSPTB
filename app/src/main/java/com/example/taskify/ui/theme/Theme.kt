package com.example.taskify.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.example.taskify.ui.theme.* // Import semua variabel warna dari color.kt

private val LightColorScheme = lightColorScheme(
    primary = PastelLemonYellow,
    onPrimary = DarkSlateGrey,
    primaryContainer = SoftYellowOchre,
    onPrimaryContainer = PureWhite,

    // Warna background & surface
    background = PureWhite,
    onBackground = DarkSlateGrey,
    surface = PureWhite,
    onSurface = DarkSlateGrey,
    surfaceVariant = PastelLemonYellow.copy(alpha = 0.2f),
    onSurfaceVariant = DarkSlateGrey,

    // Warna Aksen
    secondary = SoftYellowOchre,
    onSecondary = PureWhite,

    // Warna Feedback/Error
    error = TaskifyError,
    onError = PureWhite,
)

@Composable
fun TaskifyTheme(
    // hanya menggunakan LightColorScheme, yang dark belum diaktifkan
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}