package org.innovation.mobile

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.innovation.mobile.di.appModules
import org.innovation.mobile.presentation.navigate.AppNavigate
import org.innovation.mobile.presentation.screens.register.RegisterScreen
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    Napier.base(DebugAntilog())
    KoinApplication(
        application = {
            modules(modules = appModules)
        },
        content = {
            Navigator(
                screen = RegisterScreen,
                content = { navigator ->
                    AppNavigate.setNavigator(nav = navigator)
                    SlideTransition(navigator = navigator)
                }
            )

        }
    )
}