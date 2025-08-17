package org.innovation.mobile.presentation.screens.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import org.innovation.mobile.presentation.components.atoms.ButtonComponent
import org.innovation.mobile.presentation.components.atoms.InputComponent

@Composable
fun RegisterFormComponent(
    viewModel: RegisterViewModel,
    modifier: Modifier = Modifier
) {
    val name by viewModel.name.collectAsState()
    val lastName by viewModel.lastName.collectAsState()
    val cellPhone by viewModel.cellPhone.collectAsState()
    val email by viewModel.email.collectAsState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        InputComponent(
            modifier = modifier,
            value = name,
            placeholder = "Nombre",
            onValueChange = { viewModel.updateName(it) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
        )
        InputComponent(
            modifier = modifier,
            value = lastName,
            placeholder = "Apellido",
            onValueChange = { viewModel.updateLastName(it) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
        )
        InputComponent(
            modifier = modifier,
            value = cellPhone,
            placeholder = "Celular",
            onValueChange = { viewModel.updateCellPhone(it) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Next
            ),
        )
        InputComponent(
            modifier = modifier,
            value = email,
            placeholder = "Email",
            onValueChange = { viewModel.updateEmail(it) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
        )
        ButtonComponent(
            modifier = modifier,
            text = "guardar",
            onClick = { viewModel.register() }
        )
    }
}