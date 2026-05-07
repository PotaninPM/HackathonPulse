package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # PassportSeriesValidator
 *
 * Реализация [Validator] для поля ввода серии паспорта РФ.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, максимум 4 символа
 *
 * 2. Валидация проверяет что введено ровно 4 цифры
 */
internal object PassportSeriesValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String =
        input.replace(Regex("[^0-9]+"), "")
            .take(4)

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{4}$").matches(value.trim())
    }
}
