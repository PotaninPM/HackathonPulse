package com.khorosho.core.uikit.presentation.inputs.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.khorosho.core.uikit.R
import com.khorosho.core.uikit.WowUiConfig.TAIGA_VISUAL
import com.khorosho.core.uikit.presentation.text.WowUiText
import com.teils.core.uikit.presentation.inputs.textfield.validators.DateValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.DefaultValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.DivisionCodeValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.EmailValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.FullNameValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.INNValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.MoneyValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PassportNumberValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PassportSeriesValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PhoneNumberValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.PostalCodeValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.SNILSValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.SingleNameValidator
import com.teils.core.uikit.presentation.inputs.textfield.validators.Validator

private const val PLACEHOLDER_MAX_LINES = 1

/**
 * # WowUiTextField
 *
 * Компонент поля ввода в стиле WowUi. Поддерживает валидацию и форматирование значений при вводе.
 *
 * @param value текущее введенное значение
 * @param onValueChange обработчик изменения значения
 * @param placeholder заголовок поля ввода
 * @param modifier модификатор Compose
 * @param type задает тип поля ввода, меняя формат клавиатуры и валидацию при вводе
 * @param isSecured если `true`, скрывает текст и показывает кнопку переключения видимости
 * @param shape форма компонента
 * @param trailingView Composable-лямбда для виджетов в правом конце поля ввода
 */
@Composable
fun WowUiTextField(
    value: WowUiTextFieldValue,
    onValueChange: (WowUiTextFieldValue) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    type: WowUiTextFieldType = WowUiTextFieldType.Default,
    isSecured: Boolean = false,
    shape: Shape = RoundedCornerShape(if (TAIGA_VISUAL) 18.dp else 20.dp),
    trailingView: @Composable () -> Unit = {},
) {
    var isSecuredContentVisible by rememberSaveable { mutableStateOf(false) }

    TextField(
        value = TextFieldValue(
            value.text,
            TextRange(value.text.length)
        ),
        onValueChange = {
            val filteredValue = type.validator.filterInput(it.text)

            onValueChange(
                WowUiTextFieldValue(
                    text = filteredValue,
                    error = !type.validator.validate(filteredValue),
                )
            )
        },
        visualTransformation = if (isSecured && !isSecuredContentVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        placeholder = {
            WowUiText(
                text = placeholder,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = PLACEHOLDER_MAX_LINES,
            )
        },
        trailingIcon = {
            Row {
                trailingView()

                if (isSecured) {
                    val image = if (isSecuredContentVisible) {
                        painterResource(id = R.drawable.visible)
                    } else {
                        painterResource(id = R.drawable.invisible)
                    }

                    IconButton(onClick = { isSecuredContentVisible = !isSecuredContentVisible }) {
                        Icon(
                            painter = image,
                            contentDescription = null,
                            tint = if (value.error) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                        )
                    }
                }
            }
        },
        colors = TextFieldDefaults.colors(
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            errorTextColor = MaterialTheme.colorScheme.onSurface,
            disabledTextColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            errorContainerColor = MaterialTheme.colorScheme.surface,
            disabledContainerColor = MaterialTheme.colorScheme.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            errorPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
        singleLine = true,
        modifier = modifier
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .then(
                if (value.error) {
                    Modifier.border(1.dp, MaterialTheme.colorScheme.error, shape)
                } else Modifier
            ),
        textStyle = MaterialTheme.typography.bodyMedium,
        shape = shape,
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Done,
            keyboardType = type.validator.keyboardType
        ),
    )
}


private val WowUiTextFieldType.validator: Validator
    get() = when (this) {
        is WowUiTextFieldType.FullName -> FullNameValidator
        is WowUiTextFieldType.SingleName -> SingleNameValidator
        is WowUiTextFieldType.PassportSeries -> PassportSeriesValidator
        is WowUiTextFieldType.PassportNumber -> PassportNumberValidator
        is WowUiTextFieldType.PassportDivisionCode -> DivisionCodeValidator
        is WowUiTextFieldType.Date -> DateValidator
        is WowUiTextFieldType.INN -> INNValidator
        is WowUiTextFieldType.SNILS -> SNILSValidator
        is WowUiTextFieldType.Email -> EmailValidator
        is WowUiTextFieldType.Phone -> PhoneNumberValidator
        is WowUiTextFieldType.PostalCode -> PostalCodeValidator
        is WowUiTextFieldType.Money -> MoneyValidator
        is WowUiTextFieldType.Default -> DefaultValidator
    }
