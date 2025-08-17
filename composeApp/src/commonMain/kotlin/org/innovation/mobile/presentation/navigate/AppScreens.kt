package org.innovation.mobile.presentation.navigate

import org.innovation.mobile.domain.entities.Video


sealed class AppScreens {
    data object Splash : AppScreens()
    data object Onboard : AppScreens()
    data object Home : AppScreens()
    data object Register : AppScreens()
    data class ShowDetails(val video: Video, val startTime: Int = 0) : AppScreens()
}