package org.innovation.mobile.presentation.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import cafe.adriel.voyager.core.screen.Screen
import org.innovation.mobile.presentation.components.molecules.SearchApp
import org.innovation.mobile.presentation.screens.home.components.VideoListComponents
import org.koin.compose.viewmodel.koinViewModel

data object HomeScreen : Screen {

    @Composable
    override fun Content() {
        val homeViewModel: HomeViewModel = koinViewModel()
        val loading by homeViewModel.stateLoading.collectAsState()
        val videos by homeViewModel.stateVideos.collectAsState()
        val keyboardController = LocalSoftwareKeyboardController.current

        var searchQuery by remember { mutableStateOf("") }

        Column(modifier = Modifier.fillMaxWidth()) {
            SearchApp(
                searchQuery = searchQuery,
                onSearchQueryChange = { searchQuery = it },
                onImageSearch = {
                    homeViewModel.searchVideos(searchQuery)
                    keyboardController?.hide()
                },
            )

            Surface(
                modifier = Modifier.weight(1f).fillMaxSize()
            ) {
                Column {
                    when {
                        loading.isLoading -> {
                            Text(text = "Cargando")
                        }

                        videos.searchVideos.isEmpty() -> {
                            Text(text = "Lista de videos")
                        }

                        videos.searchVideos.isNotEmpty() -> {
                            VideoListComponents(
                                videos = videos.searchVideos,
                                onVideoClick = { video ->
                                    homeViewModel.showDetailVideo(video = video)
                                }
                            )
                        }

                        !loading.isLoading -> {
                            Text(text = "No Cargando")
                        }
                    }
                }
            }
        }
    }

}
