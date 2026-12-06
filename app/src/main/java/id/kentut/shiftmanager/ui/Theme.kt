package id.kentut.shiftmanager.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KentutColors = darkColorScheme(
    primary = Color(0xFF79A7FF),
    onPrimary = Color(0xFF062B63),
    secondary = Color(0xFFB9A4FF),
    background = Color(0xFF05070D),
    surface = Color(0xFF111722),
    surfaceVariant = Color(0xFF1B2635),
    onBackground = Color(0xFFF2F5FA),
    onSurface = Color(0xFFF2F5FA)
)

@Composable
fun KentutTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = KentutColors, content = content)
}
