package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # MoneyValidator
 *
 * Реализация [Validator] для поля ввода денежных сумм с указанием валюты.
 *
 * ## Форматирование
 * 1. При вводе остаются только цифры и точка (разделитель десятичных)
 *      2. Максимум 2 цифры после точки
 *      3. Валюта добавляется после или перед числом (например, ₽, $, €)
 *
 * 2. Валидация проверяет корректную денежную сумму (например, 12345.67)
 */
internal object MoneyValidator : Validator {

    override val keyboardType = KeyboardType.Number

    override fun filterInput(input: String): String {
        if (input.isEmpty()) return ""

        val clean = input.replace(Regex("[^0-9,]"), "")
        val parts = clean.split(",")

        val integerPart = parts.getOrNull(0)?.filter { it.isDigit() } ?: ""
        val decimalPart = parts.getOrNull(1)?.take(2) ?: ""

        return if (decimalPart.isNotEmpty()) "$integerPart,$decimalPart" else integerPart
    }


    override fun validate(value: String): Boolean {
        if (value.isEmpty()) return true
        return Regex("^\\d{1,3}(?:[\\u00A0\\d]*)?(?:,\\d{1,2})?$").matches(value.trim())
    }
}
