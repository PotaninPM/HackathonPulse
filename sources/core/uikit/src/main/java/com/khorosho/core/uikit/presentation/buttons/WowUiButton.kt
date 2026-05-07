package com.khorosho.core.uikit.presentation.buttons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.WowUiConfig.TAIGA_VISUAL
import com.khorosho.core.uikit.presentation.text.WowUiText

/**
 * # WowUiButton
 *
 * Стандартный настраиваемый компонент кнопки с необязательной иконкой и состоянием загрузки.
 * Показывает индикатор прогресса, когда `isLoading` равен `true`, и поддерживает оформление отключенного состояния.
 *
 * @param text Текстовая метка, отображаемая на кнопке.
 * @param modifier Необязательный [Modifier] для настройки разметки и стилизации.
 * @param containerColor Цвет фона кнопки.
 * @param contentColor Цвет, используемый для текста и иконки.
 * @param iconPainter Необязательный [Painter] для отображения иконки перед текстом.
 * @param isEnabled Определяет, является ли кнопка интерактивной.
 * @param isLoading Если `true`, заменяет содержимое кнопки индикатором загрузки.
 * @param onCLick Функция обратного вызова, вызываемая при нажатии на кнопку.
 */
@Composable
fun WowUiButton(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    iconPainter: Painter? = null,
    isEnabled: Boolean = true,
    isLoading: Boolean = false,
    onCLick: () -> Unit
) {
    Button(
        onClick = onCLick,
        modifier = modifier,
        contentPadding = PaddingValues(if (TAIGA_VISUAL) 20.dp else 16.dp),
        shape = RoundedCornerShape(if (TAIGA_VISUAL) 16.dp else 20.dp),
        enabled = isEnabled && !isLoading,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.4f)
        ),
    ) {
        if (!isLoading) {
            if (iconPainter != null) {
                Image(
                    painter = iconPainter,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))
            }

            WowUiText(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary.copy(
                    if (isEnabled) 1f else 0.4f
                )
            )
        } else {
            CircularProgressIndicator(
                color = contentColor,
                trackColor = Color.Transparent,
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp
            )
        }
    }
}
