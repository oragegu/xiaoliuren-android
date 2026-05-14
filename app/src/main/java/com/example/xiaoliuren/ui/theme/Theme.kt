package com.example.xiaoliuren.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AppColorScheme = lightColorScheme(
    primary = Cinnabar,
    onPrimary = WarmSurface,
    primaryContainer = GoldWash,
    onPrimaryContainer = Ink,
    secondary = Clay,
    onSecondary = WarmSurface,
    background = Cream,
    onBackground = Ink,
    surface = WarmSurface,
    onSurface = Ink,
    surfaceVariant = RicePaper,
    onSurfaceVariant = SoftInk,
    outline = ColorTokens.Outline,
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp),
)

@Composable
fun XiaoLiuRenTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}

private object ColorTokens {
    val Outline = androidx.compose.ui.graphics.Color(0xFFE6D6BD)
}
