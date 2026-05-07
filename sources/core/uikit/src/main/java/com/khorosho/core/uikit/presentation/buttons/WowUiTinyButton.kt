package com.khorosho.core.uikit.presentation.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.presentation.text.WowUiText

/**
 * # WowUiTinyButton
 *
 * Компактная версия стандартной кнопки, предназначенная для второстепенных действий или интерфейсов с ограниченным пространством.
 * Поддерживает необязательную иконку и отключенное состояние.
 *
 * @param text Текстовая метка, отображаемая на кнопке.
 * @param modifier Необязательный [Modifier] для настройки разметки и стилизации.
 * @param containerColor Цвет фона кнопки.
 * @param contentColor Цвет, используемый для текста и иконки.
 * @param iconPainter Необязательный [Painter] для отображения иконки перед текстом.
 * @param onCLick Функция обратного вызова, вызываемая при нажатии на кнопку.
 */
@Composable
fun WowUiTinyButton(
    text: String,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    isEnabled: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    contentPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
    iconPainter: Painter? = null,
    onCLick: () -> Unit
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .background(containerColor)
            .clickable(
                onClick = {
                    if (isEnabled) {
                        onCLick()
                    } else Unit
                }
            )
            .padding(contentPadding),
        horizontalArrangement = Arrangement.Center,
    ) {
        if (iconPainter != null) {
            Icon(
                painter = iconPainter,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(16.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))
        }

        Box(
            contentAlignment = Alignment.Center
        ) {
            WowUiText(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor,
                maxLines = 1,
                modifier = Modifier.alpha(if (isLoading) 0f else 1f)
            )

            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = contentColor,
                    strokeWidth = 2.dp
                )
            }
        }
    }
}
