package org.innovation.mobile.presentation.screens.video

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun PlatformVideoPlayer(
    videoId: String,
    modifier: Modifier,
    onStateUpdate: (VideoPlayerEvent) -> Unit
)