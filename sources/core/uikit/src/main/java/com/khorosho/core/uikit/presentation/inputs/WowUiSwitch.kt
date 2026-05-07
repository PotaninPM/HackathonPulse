package com.khorosho.core.uikit.presentation.inputs

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * # WowUiSwitch
 *
 * Пользовательский компонент switch, стилизованный в соответствии с цветовой схемой приложения.
 * Используется для переключения между двумя состояниями, например включено/выключено или активно/неактивно.
 *
 * @param checked Показывает, находится ли switch сейчас в положении "включено".
 * @param onCheckedChange Функция обратного вызова, вызываемая при изменении состояния switch.
 */
@Composable
fun WowUiSwitch(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
            checkedTrackColor = MaterialTheme.colorScheme.primary,
            checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
            checkedBorderColor = Color.Transparent,
            uncheckedTrackColor = MaterialTheme.colorScheme.tertiary,
            uncheckedThumbColor = MaterialTheme.colorScheme.onPrimary,
            uncheckedBorderColor = Color.Transparent
        )
    )
}
