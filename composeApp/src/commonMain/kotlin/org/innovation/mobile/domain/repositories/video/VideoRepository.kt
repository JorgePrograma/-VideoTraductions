package org.innovation.mobile.domain.repositories.video

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.domain.entities.Video

interface VideoRepository {
    suspend fun searchVideos(query: String): ResultResponse<List<Video>, DataError.Remote>
}