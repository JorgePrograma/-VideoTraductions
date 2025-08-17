package org.innovation.mobile.di

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.cio.CIO
import org.innovation.mobile.core.http.HttpClientFactory
import org.innovation.mobile.domain.repositories.video.VideoRepository
import org.innovation.mobile.domain.usecases.GetSearchVideos
import org.innovation.mobile.infrastructure.datasources.video.VideoDatasource
import org.innovation.mobile.infrastructure.datasources.video.VideoDatasourceImpl
import org.innovation.mobile.infrastructure.mappers.VideoMapper
import org.innovation.mobile.infrastructure.repositories.videos.VideoRepositoryImpl
import org.innovation.mobile.presentation.screens.home.HomeViewModel
import org.innovation.mobile.presentation.screens.register.RegisterViewModel
import org.innovation.mobile.presentation.screens.splash.SplashViewModel
import org.innovation.mobile.presentation.screens.video.VideoPlayerViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModules = module {
        single<HttpClientEngine> { CIO.create() }
        single { HttpClientFactory.create(get()) }

    factoryOf(::VideoMapper)

    single<VideoDatasource> { VideoDatasourceImpl(get()) }
    single<VideoRepository> { VideoRepositoryImpl(datasource = get(), videoMapper = get()) }

    single { GetSearchVideos(videoRepository = get()) }

    // view models
    viewModel { SplashViewModel() }
    viewModel { HomeViewModel(getSearchVideos = get()) }
    viewModel { VideoPlayerViewModel() }
    viewModel { RegisterViewModel() }
}