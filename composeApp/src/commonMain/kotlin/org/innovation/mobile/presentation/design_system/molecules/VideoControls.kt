package org.innovation.mobile.presentation.design_system.molecules

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.innovation.mobile.presentation.design_system.atoms.PlayButton
import org.innovation.mobile.presentation.design_system.atoms.VideoProgressSlider
import org.innovation.mobile.presentation.store.VideoPlayerState

@Composable
fun VideoControls(
    state: VideoPlayerState,
    onPlayPause: () -> Unit,
    onSeek: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.background(Color.Green)) {
        VideoProgressSlider(
            progress = state.currentPosition.toFloat() / state.duration.toFloat(),
            bufferProgress = state.bufferedPercentage.toFloat() / 100f,
            onValueChange = onSeek
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            PlayButton(
                isPlaying = state.isPlaying,
                onClick = onPlayPause
            )
            Text(
                text = "${state.currentPosition} / ${state.duration}",
                color = Color.White
            )
        }
    }
}