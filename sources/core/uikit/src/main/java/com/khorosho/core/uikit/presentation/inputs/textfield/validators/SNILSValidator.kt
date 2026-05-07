package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # SNILSValidator
 *
 * Реализация [Validator] для поля ввода СНИЛС.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, автоматически форматируется как
 *    XXX-XXX-XXX YY (максимум 11 цифр)
 *
 * 2. Валидация проверяет что введено 11 цифр в формате XXX-XXX-XXX YY
 */
internal object SNILSValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String {
        val digits = input.filter { it.isDigit() }.take(11)
        val sb = StringBuilder()

        for (i in digits.indices) {
            if (i == 3 || i == 6) sb.append('-')
            if (i == 9) sb.append(' ')
            sb.append(digits[i])
        }

        return sb.toString()
    }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{3}-\\d{3}-\\d{3} \\d{2}$").matches(value.trim())
    }
}
