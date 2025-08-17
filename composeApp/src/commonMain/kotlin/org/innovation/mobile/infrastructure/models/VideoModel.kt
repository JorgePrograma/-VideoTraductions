
package org.innovation.mobile.infrastructure.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoModel(
    val kind: String,
    val etag: String,
    val nextPageToken: String,
    val regionCode: String,
    val pageInfo: PageInfo,
    val items: List<Item>
)

@Serializable
data class Item(
    val kind: String,
    val etag: String,
    val id: ID,
    val snippet: Snippet
)

@Serializable
data class ID(
    val kind: String,

    @SerialName("videoId")
    val videoID: String? = null,

    @SerialName("channelId")
    val channelID: String? = null
)

@Serializable
data class Snippet(
    val publishedAt: String,

    @SerialName("channelId")
    val channelID: String,

    val title: String,
    val description: String,
    val thumbnails: Thumbnails,
    val channelTitle: String,
    val liveBroadcastContent: String,
    val publishTime: String
)

@Serializable
data class Thumbnails(
    val default: Default,
    val medium: Default,
    val high: Default
)

@Serializable
data class Default(
    val url: String,
    val width: Long? = null,
    val height: Long? = null
)

@Serializable
data class PageInfo(
    val totalResults: Long,
    val resultsPerPage: Long
)
