package org.innovation.mobile.presentation.screens

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.innovation.mobile.di.appModules
import org.innovation.mobile.presentation.navigate.AppNavigate
import org.innovation.mobile.presentation.screens.splash.SplashScreen
import org.koin.compose.KoinApplication

@Composable
fun App() {
    Napier.base(DebugAntilog())
    KoinApplication(
        application = {
            modules(appModules)
        },
        content = {
            Navigator(
                screen = SplashScreen,
                content = { navigator ->
                    AppNavigate.setNavigator(navigator)
                    SlideTransition(navigator = navigator)
                }
            )
        }
    )
}