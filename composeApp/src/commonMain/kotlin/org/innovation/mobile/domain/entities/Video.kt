package org.innovation.mobile.domain.entities

data class Video(
    val id: String,
    val title: String,
    val description: String,
    val thumbnailUrl: String,
    val videoUrl: String,
    val chanelId:String,
    val chanelTitle:String,
    val publishTime:String
)
