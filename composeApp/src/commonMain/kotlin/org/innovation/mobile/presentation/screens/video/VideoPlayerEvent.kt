package org.innovation.mobile.presentation.screens.video

sealed class VideoPlayerEvent {
    data class PlaybackStateChanged(val isPlaying: Boolean) : VideoPlayerEvent()
    data class PositionChanged(val currentPosition: Long) : VideoPlayerEvent()
    data class DurationChanged(val duration: Long) : VideoPlayerEvent()
    data class BufferingUpdate(val bufferedPercentage: Int) : VideoPlayerEvent()
    data class ErrorOccurred(val error: Throwable) : VideoPlayerEvent()
}
