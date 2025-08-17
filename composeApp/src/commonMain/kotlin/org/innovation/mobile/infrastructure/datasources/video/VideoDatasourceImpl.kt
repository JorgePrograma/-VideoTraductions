package org.innovation.mobile.infrastructure.datasources.video

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import org.innovation.mobile.core.constants.Config
import org.innovation.mobile.core.constants.EndPoints
import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.core.http.safeCall
import org.innovation.mobile.infrastructure.models.VideoModel

class VideoDatasourceImpl(private val httpClient: HttpClient) : VideoDatasource {

    override suspend fun searchVideos(query: String): ResultResponse<VideoModel, DataError.Remote> {
        return safereCall {

            val twoYearsAgo =
                Clock.System.now().minus(2, DateTimeUnit.YEAR, TimeZone.currentSystemDefault())

            httpClient.get(urlString = EndPoints.SEARCH_VIDEO) {
                parameter("part", Config.API_PART_YOU_TUBE)
                parameter("q", "$query tecnología OR 'desarrollo de aplicaciones' OR programación")
                parameter("key", Config.API_KEY_YOU_TUBE)
                parameter("maxResults", 50)
                parameter("type", Config.API_TYPE_YOU_TUBE)
                parameter("order", "relevance") // date / relevance
                parameter("publishedAfter", twoYearsAgo)
            }
        }

    }
}