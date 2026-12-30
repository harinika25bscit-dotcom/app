package com.learnova.heritage.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Terracotta = Color(0xFFB84A27)
private val SandstoneGold = Color(0xFFD99B26)
private val DeepIndigo = Color(0xFF1E3A5F)
private val IvoryParchment = Color(0xFFFAF6F0)
private val WarmSurface = Color(0xFFF3ECE1)
private val DarkEspresso = Color(0xFF1C1613)
private val DarkCard = Color(0xFF2A211C)

private val LightColors = lightColorScheme(
    primary = Terracotta,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBD0),
    onPrimaryContainer = Color(0xFF3E1002),
    secondary = DeepIndigo,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD4E3FF),
    onSecondaryContainer = Color(0xFF001C3B),
    tertiary = SandstoneGold,
    onTertiary = Color.White,
    background = IvoryParchment,
    onBackground = Color(0xFF201A17),
    surface = IvoryParchment,
    onSurface = Color(0xFF201A17),
    surfaceVariant = WarmSurface,
    onSurfaceVariant = Color(0xFF52443D)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB59D),
    onPrimary = Color(0xFF5F1600),
    primaryContainer = Color(0xFF8C2D11),
    onPrimaryContainer = Color(0xFFFFDBD0),
    secondary = Color(0xFFA6C8FF),
    onSecondary = Color(0xFF00315F),
    secondaryContainer = Color(0xFF0D477E),
    onSecondaryContainer = Color(0xFFD4E3FF),
    tertiary = Color(0xFFF5C156),
    onTertiary = Color(0xFF412D00),
    background = DarkEspresso,
    onBackground = Color(0xFFEDE0D9),
    surface = DarkEspresso,
    onSurface = Color(0xFFEDE0D9),
    surfaceVariant = DarkCard,
    onSurfaceVariant = Color(0xFFD7C2B9)
)

@Composable
fun LearnovaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
