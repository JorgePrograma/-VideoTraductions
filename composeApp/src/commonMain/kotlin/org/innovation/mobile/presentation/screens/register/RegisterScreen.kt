package org.innovation.mobile.presentation.screens.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.koin.compose.viewmodel.koinViewModel

data object RegisterScreen : Screen {

    @Composable
    override fun Content() {
        val registerViewModel: RegisterViewModel = koinViewModel()
        Surface {
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                Text(text = "Crea tu cuenta", style = MaterialTheme.typography.subtitle1)
                RegisterFormComponent(
                    modifier = Modifier,
                    viewModel = registerViewModel
                )
                Text(text = "registrarse con")
                RegisterOptionsComponents(
                    viewModel = registerViewModel,
                    modifier = Modifier
                )
            }
        }
    }
}