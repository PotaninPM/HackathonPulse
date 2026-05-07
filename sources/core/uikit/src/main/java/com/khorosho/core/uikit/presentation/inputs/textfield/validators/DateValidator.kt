package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # DateValidator
 *
 * Реализация [Validator] для поля ввода даты в формате ДД.ММ.ГГГГ.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры, вставляются точки как разделители
 *    между днем, месяцем и годом (ДД.ММ.ГГГГ), максимум 8 цифр
 *
 * 2. Валидация проверяет что день в пределах 01-31, месяц 01-12, год 4 цифры
 */
internal object DateValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String {
        val d = input.filter { it.isDigit() }.take(8)
        return listOf(d.take(2), d.drop(2).take(2), d.drop(4))
            .filter { it.isNotEmpty() }
            .joinToString(".")
    }

    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^(0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.\\d{4}$").matches(value.trim())
    }
}
