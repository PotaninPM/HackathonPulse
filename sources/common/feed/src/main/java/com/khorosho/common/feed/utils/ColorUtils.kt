package com.khorosho.common.feed.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.ColorUtils

fun String.parseColorOrDefault(default: Color = Color.Gray): Color {
    return try {
        if (!this.startsWith("#")) {
            Color(android.graphics.Color.parseColor("#$this"))
        } else {
            Color(android.graphics.Color.parseColor(this))
        }
    } catch (e: Exception) {
        default
    }
}

fun Color.contrastingTextColor(): Color {
    val luminance = ColorUtils.calculateLuminance(this.toArgb())
    return if (luminance > 0.5) Color.Black else Color.White
}
