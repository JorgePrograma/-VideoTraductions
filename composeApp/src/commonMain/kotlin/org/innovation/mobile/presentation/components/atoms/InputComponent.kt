package org.innovation.mobile.presentation.components.atoms

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

/**
 * Reusable InputComponent for handling text input with customizable options.
 *
 * @param value The current value of the input field.
 * @param onValueChange Callback triggered when the input value changes.
 * @param modifier Modifier to be applied to the input field.
 * @param placeholder The placeholder text to display when the input is empty.
 * @param leadingIcon The icon to display at the start of the input field.
 * @param trailingIcon The icon to display at the end of the input field.
 * @param keyboardOptions Options for configuring the keyboard input.
 * @param keyboardActions Actions to be triggered based on keyboard events.
 * @param singleLine Whether the input field should be limited to a single line.
 * @param visualTransformation Transformation to apply to the input text (e.g., password masking).
 * @param backgroundColor The background color of the input field.
 * @param textColor The color of the input text.
 * @param placeholderColor The color of the placeholder text.
 * @param iconTint The tint color for the icons.
 * @param shape The shape of the input field's corners.
 */
@Composable
fun InputComponent(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    backgroundColor: Color = MaterialTheme.colors.surface,
    textColor: Color = MaterialTheme.colors.onSurface,
    placeholderColor: Color = MaterialTheme.colors.onSurface.copy(alpha = 0.5f),
    iconTint: Color = MaterialTheme.colors.onSurface.copy(alpha = 0.66f),
    shape: RoundedCornerShape = RoundedCornerShape(12.dp)
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        placeholder = {
            Text(
                text = placeholder,
                color = placeholderColor
            )
        },
        leadingIcon = if (leadingIcon != null) {
            {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = "Leading Icon",
                    tint = iconTint
                )
            }
        } else null,
        trailingIcon = if (trailingIcon != null) {
            {
                AnimatedVisibility(visible = value.isNotBlank()) {
                    IconButton(
                        onClick = { onValueChange("") }
                    ) {
                        Icon(
                            imageVector = trailingIcon,
                            contentDescription = "Clear Input",
                            tint = iconTint
                        )
                    }
                }
            }
        } else null,
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        visualTransformation = visualTransformation,
        colors = androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors(
            textColor = textColor,
            backgroundColor = backgroundColor,
            focusedBorderColor = MaterialTheme.colors.primary,
            unfocusedBorderColor = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
        )
    )
}