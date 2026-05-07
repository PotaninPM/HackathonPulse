package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # DivisionCodeValidator
 *
 * Реализация [Validator] для поля ввода кода подразделения паспорта РФ.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, вставляется дефис между первой
 *    и второй частью: XXX-XXX, максимум 6 цифр
 *
 * 2. Валидация проверяет что код состоит ровно из 6 цифр с дефисом
 */
internal object DivisionCodeValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String =
        input.replace(Regex("[^0-9]+"), "")
            .take(6)
            .let { digits ->
                if (digits.length > 3) digits.take(3) + "-" + digits.drop(3) else digits
            }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{3}-\\d{3}$").matches(value.trim())
    }
}
