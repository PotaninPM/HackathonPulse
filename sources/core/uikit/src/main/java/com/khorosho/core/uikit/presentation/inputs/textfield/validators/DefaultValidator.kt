package com.teils.core.uikit.presentation.inputs.textfield.validators

import androidx.compose.ui.text.input.KeyboardType

/**
 * # DefaultValidator
 *
 * Реализация [Validator] для любого текста, без форматирования.
 */
internal object DefaultValidator : Validator {

    override val keyboardType = KeyboardType.Unspecified

    override fun filterInput(input: String): String = input
    override fun validate(value: String): Boolean = true
}