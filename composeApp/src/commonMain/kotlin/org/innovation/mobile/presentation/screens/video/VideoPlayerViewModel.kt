package org.innovation.mobile.presentation.screens.video

import org.innovation.mobile.presentation.store.VideoPlayerState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class VideoPlayerViewModel : ViewModel() {
    private val _state = MutableStateFlow(VideoPlayerState())
    val state: StateFlow<VideoPlayerState> = _state

    fun handlePlayerEvent(event: VideoPlayerEvent) {
        when (event) {
            is VideoPlayerEvent.PlaybackStateChanged -> {
                _state.update { it.copy(isPlaying = event.isPlaying) }
            }

            is VideoPlayerEvent.PositionChanged -> {
                _state.update { it.copy(currentPosition = event.currentPosition) }
            }

            is VideoPlayerEvent.DurationChanged -> {
                _state.update { it.copy(duration = event.duration) }
            }

            is VideoPlayerEvent.BufferingUpdate -> {
                _state.update { it.copy(bufferedPercentage = event.bufferedPercentage) }
            }

            is VideoPlayerEvent.ErrorOccurred -> {
                _state.update { it.copy(error = event.error) }
            }
        }
    }

    fun togglePlayback() {
        _state.update { it.copy(isPlaying = !it.isPlaying) }
    }

    fun seekTo(position: Float) {
        val newPosition = (position * _state.value.duration).toLong()
        _state.update { it.copy(currentPosition = newPosition) }
    }
}
