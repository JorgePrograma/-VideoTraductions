package org.innovation.mobile.presentation.screens.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.innovation.mobile.presentation.components.atoms.ButtonIconComponent

@Composable
fun RegisterOptionsComponents(
    viewModel: RegisterViewModel,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ButtonIconComponent(
            onClick = { viewModel.RegisterWithOptionGoogle() },
            icon = Icons.Default.Search,
            contentDescription = "Sign in with Google"
        )
        ButtonIconComponent(
            onClick = { viewModel.RegisterWithOptionFacebook() },
            icon = Icons.Default.Done,
            contentDescription = "Sign in with Facebook"
        )
        ButtonIconComponent(
            onClick = { viewModel.RegisterWithOptionTwitter() },
            icon = Icons.Default.Add,
            contentDescription = "Sign in with Twitter"
        )
    }
}