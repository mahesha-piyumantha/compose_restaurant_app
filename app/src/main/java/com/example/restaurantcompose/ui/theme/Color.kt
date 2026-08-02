package com.example.restaurantcompose.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val AppBackground = Color(0xFF141414)
val AppSurface = Color(0xFF1E1E1E)
val AppSurfaceHigh = Color(0xFF262626)

val Green = Color(0xFF3ECF6E)
val GreenDim = Color(0xFF2A8F4C)

val TextPrimary = Color(0xFFF5F5F5)
val TextSecondary = Color(0xFFA0A0A0)
val TextMuted = Color(0xFF6B6B6B)

// One fixed color per stamp — no gradients. Picked deterministically per cuisine type.
val stampColors = listOf(
    Color(0xFF3ECF6E), // green
    Color(0xFFE0A83E), // amber
    Color(0xFFE0623E), // rust
    Color(0xFF3E8EE0), // blue
    Color(0xFFB03EE0), // purple
    Color(0xFFE03E7A), // rose
)