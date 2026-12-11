package com.outhebuilder.talkativebible.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Navy = Color(0xFF14243A)
private val Gold = Color(0xFFC9A45C)
private val Cream = Color(0xFFF7F3EA)
private val Ink = Color(0xFF1F2937)

@Composable
fun TalkativeBibleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy, secondary = Gold, background = Cream,
            surface = Color.White, onSurface = Ink, onPrimary = Color.White
        ),
        content = content
    )
}
