package org.innovation.mobile.presentation.screens.video

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.innovation.mobile.presentation.store.VideoPlayerState

@Composable
actual fun PlatformVideoPlayer(
    videoId: String,
    modifier: Modifier,
    onStateUpdate: (VideoPlayerEvent) -> Unit
) {
    /* UIKitView(
         factory = {
             AVPlayerViewController().apply {
                 player = AVPlayer(url = NSURL(string = url)!!)
                 player?.play()
             }
         },
         modifier = modifier
     )*/
}