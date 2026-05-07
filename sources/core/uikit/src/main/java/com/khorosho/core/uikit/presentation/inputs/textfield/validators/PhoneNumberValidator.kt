package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # PhoneNumberValidator
 *
 * Реализация [Validator] для поля ввода номера телефона.
 *
 * ## Форматирование
 * 1. При вводе автоматически добавляется формат: +X XXX XXX XX XX, максимум 11 цифр
 *
 * 3. Валидация проверяет, что введено 11 цифр в формате российского номера
 */
internal object PhoneNumberValidator : Validator {

    override val keyboardType = KeyboardType.Phone

    override fun filterInput(input: String): String {
        val digits = input.filter { it.isDigit() }.take(11)
        if (digits.isEmpty()) return ""

        return buildString {
            append("+").append(digits[0])
            digits.drop(1).forEachIndexed { i, d ->
                when (i) {
                    0, 3, 6, 8 -> append(" ")
                }
                append(d)
            }
        }
    }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\+\\d+ \\d{3} \\d{3} \\d{2} \\d{2}$").matches(value)
    }
}