package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # PostalCodeValidator
 *
 * Реализация [Validator] для поля ввода почтового индекса.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры.
 *
 * 2. Валидация проверяет стандартный формат почтового индекса:
 *    - Минимум 5 цифр
 *    - Максимум 6 цифр
 */
internal object PostalCodeValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String =
        input.replace(Regex("[^0-9]+"), "").take(6)

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{5,6}$").matches(value.trim())
    }
}