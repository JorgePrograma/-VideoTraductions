package org.innovation.mobile.presentation.navigate

import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import org.innovation.mobile.presentation.screens.home.HomeScreen
import org.innovation.mobile.presentation.screens.onboard.OnboardScreen
import org.innovation.mobile.presentation.screens.register.RegisterScreen
import org.innovation.mobile.presentation.screens.splash.SplashScreen
import org.innovation.mobile.presentation.screens.video.ShowVideoScreen

object AppNavigate {
    private var navigator: Navigator? = null

    fun setNavigator(nav: Navigator) {
        navigator = nav
    }

    fun navigateTo(screen: AppScreens) {
        navigator?.let {
            when (screen) {
                AppScreens.Splash -> navigateToPush(SplashScreen)
                AppScreens.Onboard -> navigateToPush(OnboardScreen)
                AppScreens.Register -> navigateToPush(RegisterScreen)
                is AppScreens.ShowDetails -> {
                    navigateToPush(
                        ShowVideoScreen(
                            video = screen.video,
                            startTime = screen.startTime
                        )
                    )
                }
                AppScreens.Home -> navigateToHome()
            }
        } ?: throw IllegalStateException("Navegacion no inicializada")
    }

    private fun navigateToPush(screen: Screen) {
        navigator?.push(screen)
    }

    private fun navigateToHome() {
        navigator?.let { nav ->
            nav.popUntil { it == HomeScreen }
            if (nav.lastItem != HomeScreen) {
                nav.push(HomeScreen)
            }
        }
    }

    fun goBack() {
        navigator?.pop()
    }

    fun replaceCurrentScreen(screen: Screen) {
        navigator?.replace(screen)
    }
}