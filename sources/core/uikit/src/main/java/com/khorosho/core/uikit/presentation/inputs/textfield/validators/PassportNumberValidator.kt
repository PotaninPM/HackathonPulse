package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # PassportNumberValidator
 *
 * Реализация [Validator] для поля ввода номера паспорта РФ.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, максимум 6 символов
 *
 * 2. Валидация проверяет что введено ровно 6 цифр
 */
internal object PassportNumberValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String =
        input.replace(Regex("[^0-9]+"), "")
            .take(6)

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{6}$").matches(value.trim())
    }
}
