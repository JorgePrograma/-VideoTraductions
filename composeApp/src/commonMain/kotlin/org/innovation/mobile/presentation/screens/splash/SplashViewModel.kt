package org.innovation.mobile.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.innovation.mobile.presentation.navigate.AppNavigate
import org.innovation.mobile.presentation.navigate.AppScreens

class SplashViewModel : ViewModel() {
    private val _countDown = MutableStateFlow(2)
    val countDown = _countDown.asStateFlow()

    init {
        startCountdown()
    }

    private fun startCountdown() {
        viewModelScope.launch {
            while (_countDown.value > 0) {
                delay(2000)
                _countDown.value -= 1
            }
            AppNavigate.navigateTo(screen = AppScreens.Home)
        }
    }

}