package org.innovation.mobile.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.domain.entities.Video
import org.innovation.mobile.domain.usecases.GetSearchVideos
import org.innovation.mobile.presentation.navigate.AppNavigate
import org.innovation.mobile.presentation.navigate.AppScreens
import org.innovation.mobile.presentation.store.LoadingState
import org.innovation.mobile.presentation.store.VideosState

class HomeViewModel(
    private val getSearchVideos: GetSearchVideos
) : ViewModel() {
    private val _stateVideos = MutableStateFlow(VideosState())
    val stateVideos = _stateVideos.asStateFlow()

    private val _stateLoading = MutableStateFlow(LoadingState())
    val stateLoading = _stateLoading.asStateFlow()

    fun searchVideos(query: String) {
        Napier.i("debug $query")
        viewModelScope.launch {
            _stateLoading.value = _stateLoading.value.copy(isLoading = true)
            when (val result = getSearchVideos(query = query)) {
                is ResultResponse.Success -> {
                    _stateLoading.value = _stateLoading.value.copy(isLoading = false)
                    _stateVideos.value = _stateVideos.value.copy(
                        searchVideos = result.data
                    )
                }

                is ResultResponse.Error -> {
                    _stateLoading.value =
                        _stateLoading.value.copy(isLoading = false, error = result.error.toString())
                }
            }
        }
    }

    fun showDetailVideo(video: Video) {
        AppNavigate.navigateTo(
            screen = AppScreens.ShowDetails(
                video = video,
                startTime = 0
            )
        )
    }
}
