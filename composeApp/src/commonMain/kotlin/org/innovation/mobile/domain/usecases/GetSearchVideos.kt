package org.innovation.mobile.domain.usecases

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.domain.entities.Video
import org.innovation.mobile.domain.repositories.video.VideoRepository

class GetSearchVideos(
    private val videoRepository: VideoRepository
) {
    suspend operator fun invoke(query: String): ResultResponse<List<Video>, DataError.Remote> {
        return videoRepository.searchVideos(query = query)
    }
}