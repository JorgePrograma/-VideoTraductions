package org.innovation.mobile.presentation.store

import org.innovation.mobile.domain.entities.Video

data class VideosState(
    val searchVideos: List<Video> = emptyList(),
    val videosFavorites: List<Video> = emptyList(),
    val videosShow: List<Video> = emptyList()
)