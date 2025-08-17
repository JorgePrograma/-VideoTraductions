package org.innovation.mobile.infrastructure.mappers

import org.innovation.mobile.core.base.mapper.BaseMapper
import org.innovation.mobile.domain.entities.Video
import org.innovation.mobile.infrastructure.models.VideoModel

class VideoMapper : BaseMapper<VideoModel, List<Video>>() {
    override fun mapFrom(input: VideoModel): List<Video> {
        return input.items.mapNotNull { item ->
            item.id.videoID?.let { videoId ->
                Video(
                    id = videoId,
                    title = item.snippet.title,
                    description = item.snippet.description,
                    thumbnailUrl = item.snippet.thumbnails.medium.url,
                    videoUrl = "https://www.youtube.com/watch?v=$videoId",
                    chanelId = item.snippet.channelID,
                    chanelTitle =  item.snippet.channelTitle,
                    publishTime = item.snippet.publishTime
                )
            }
        }
    }

    override fun mapTo(output: List<Video>): VideoModel {
        throw UnsupportedOperationException("Mapping from domain to infrastructure model is not supported")
    }
}
