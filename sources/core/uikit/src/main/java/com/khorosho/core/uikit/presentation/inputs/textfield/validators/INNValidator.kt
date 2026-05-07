package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # INNValidator
 *
 * Реализация [Validator] для поля ввода ИНН физического лица.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, максимум 12 символов
 *
 * 2. Валидация проверяет что введено ровно 12 цифр
 */
internal object INNValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String =
        input.replace(Regex("[^0-9]+"), "")
            .take(12)

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{12}$").matches(value.trim())
    }
}
