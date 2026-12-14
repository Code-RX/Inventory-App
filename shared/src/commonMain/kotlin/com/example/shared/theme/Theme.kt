package com.example.shared.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand palette, copied from app/src/main/res/values/colors.xml
val Primary         = Color(0xFF0A3370)
val Accent          = Color(0xFFEAB10F)
val BackgroundLight = Color(0xFFFFFDF6)
val CardLight       = Color(0xFFFFFFFF)
val TextPrimary     = Color(0xFF1F2937)
val TextSecondary   = Color(0xFF546E7A)
val Divider         = Color(0xFFE5E7EB)
val StatusOut       = Color(0xFFD32F2F)
val StatusLow       = Color(0xFFF57C00)
val StatusIn        = Color(0xFF388E3C)

private val Scheme = lightColorScheme(
    primary      = Primary,
    onPrimary    = Color.White,
    secondary    = Accent,
    onSecondary  = Color.Black,
    background   = BackgroundLight,
    onBackground = TextPrimary,
    surface      = CardLight,
    onSurface    = TextPrimary,
    error        = StatusOut
)

@Composable
fun InventoryTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}
