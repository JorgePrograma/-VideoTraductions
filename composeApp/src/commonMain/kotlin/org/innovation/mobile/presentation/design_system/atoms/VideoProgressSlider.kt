package org.innovation.mobile.presentation.design_system.atoms

import androidx.compose.material.Slider
import androidx.compose.material.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun VideoProgressSlider(
    progress: Float,
    bufferProgress: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Slider(
        value = progress,
        onValueChange = onValueChange,
        valueRange = 0f..1f,
        modifier = modifier,
        colors = SliderDefaults.colors(
            thumbColor = Color.Yellow,
            activeTrackColor = Color.Red
        )
    )
}