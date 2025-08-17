package org.innovation.mobile.presentation.screens.video

import androidx.compose.foundation.layout.*
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import io.github.aakira.napier.Napier
import org.innovation.mobile.domain.entities.Video

data class ShowVideoScreen(
    private val video: Video,
    private val startTime: Int = 0
) : Screen {

    @Composable
    override fun Content() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top, // Alinea los elementos hacia la parte superior
            horizontalAlignment = Alignment.Start // Alinea los textos a la izquierda
        ) {
            // Reproductor de video (parte superior)
            PlatformVideoPlayer(
                videoId = video.id, // Asegúrate de que video.id sea un ID válido
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f), // Proporción 16:9 para el reproductor
                onStateUpdate = { }
            )

            Spacer(modifier = Modifier.height(16.dp)) // Espacio entre el video y los textos

            // Título del video
            Text(
                text = video.title,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Información del canal (ID y título)
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Espaciado entre los textos del canal
            ) {
                Text(text = "Canal ID: ${video.chanelId}")
                Text(text = "Título del Canal: ${video.chanelTitle}")
            }
        }
    }
}
