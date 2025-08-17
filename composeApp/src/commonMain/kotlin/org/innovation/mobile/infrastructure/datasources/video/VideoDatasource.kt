package org.innovation.mobile.infrastructure.datasources.video

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.infrastructure.models.VideoModel

interface VideoDatasource {
    suspend fun searchVideos(query: String): ResultResponse<VideoModel, DataError.Remote>
}