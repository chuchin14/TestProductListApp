package com.example.productlistapp.core.extensions

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Unspecified
import androidx.core.graphics.toColorInt

fun String.Companion.empty() = STRING_EMPTY

fun String.toColor() = if (this.isBlank()) Unspecified else Color(color = toColorInt())

private const val STRING_EMPTY = ""