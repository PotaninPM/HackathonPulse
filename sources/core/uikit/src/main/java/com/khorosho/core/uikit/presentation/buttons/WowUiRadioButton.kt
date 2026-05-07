package com.khorosho.core.uikit.presentation.buttons

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.Composable

/**
 * # WowUiRadioButton
 *
 * Пользовательский компонент radio button, стилизованный в соответствии с цветовой схемой приложения.
 * Используется для выбора одного варианта из группы.
 *
 * @param selected Показывает, выбран ли radio button в текущий момент.
 * @param onClick Функция обратного вызова, вызываемая при нажатии на radio button.
 */
@Composable
fun WowUiRadioButton(selected: Boolean, onClick: () -> Unit) {
    RadioButton(
        selected = selected,
        onClick = onClick,
        colors = RadioButtonDefaults.colors(
            selectedColor = MaterialTheme.colorScheme.primary,
            unselectedColor = MaterialTheme.colorScheme.tertiary,
        )
    )
}
