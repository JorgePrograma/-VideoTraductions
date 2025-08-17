package org.innovation.mobile.presentation.store

data class VideoPlayerState(
    val isPlaying: Boolean = false,
    val currentPosition: Long = 0L,
    val duration: Long = 0L,
    val bufferedPercentage: Int = 0,
    val error: Throwable? = null
)