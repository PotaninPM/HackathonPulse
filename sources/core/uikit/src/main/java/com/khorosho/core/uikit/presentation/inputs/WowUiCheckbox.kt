package com.khorosho.core.uikit.presentation.inputs

import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * # WowUiCheckbox
 *
 * Пользовательский компонент checkbox, стилизованный в соответствии с цветовой схемой приложения.
 * Используется для переключения бинарного состояния.
 *
 * @param checked Показывает, выбран ли checkbox в текущий момент.
 * @param onCheckedChange Функция обратного вызова, вызываемая при изменении состояния checkbox.
 */
@Composable
fun WowUiCheckbox(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Checkbox(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = CheckboxDefaults.colors(
            checkedColor = MaterialTheme.colorScheme.primary,
            checkmarkColor = MaterialTheme.colorScheme.onPrimary,
            uncheckedColor = MaterialTheme.colorScheme.tertiary,
        )
    )
}
