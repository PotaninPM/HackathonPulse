package com.khorosho.core.uikit.presentation.utils

import androidx.compose.ui.graphics.Color
import android.graphics.Color as AndroidColor

/** Расширение, которое переводит hex-строку в [androidx.compose.ui.graphics.Color]*/
fun String.toColor() = Color(AndroidColor.parseColor(trim()))