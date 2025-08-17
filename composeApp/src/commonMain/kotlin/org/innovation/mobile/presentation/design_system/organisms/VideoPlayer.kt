package org.innovation.mobile.presentation.design_system.organisms

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.innovation.mobile.presentation.screens.video.PlatformVideoPlayer
import org.innovation.mobile.presentation.screens.video.VideoPlayerViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun VideoPlayer(
    videoUrl: String,
    viewModel: VideoPlayerViewModel = koinViewModel(),
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {

    }
}