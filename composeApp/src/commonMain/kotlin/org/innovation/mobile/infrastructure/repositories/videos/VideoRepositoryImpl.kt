package org.innovation.mobile.infrastructure.repositories.videos

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.domain.entities.Video
import org.innovation.mobile.domain.repositories.video.VideoRepository
import org.innovation.mobile.infrastructure.datasources.video.VideoDatasource
import org.innovation.mobile.infrastructure.mappers.VideoMapper

class VideoRepositoryImpl(
    private val datasource: VideoDatasource,
    private val videoMapper: VideoMapper
) : VideoRepository {

    override suspend fun searchVideos(query: String): ResultResponse<List<Video>, DataError.Remote> {
        return when (val result = datasource.searchVideos(query = query)) {
            is ResultResponse.Success -> ResultResponse.Success(videoMapper.mapFrom(result.data))
            is ResultResponse.Error -> ResultResponse.Error(result.error)
        }
    }

}