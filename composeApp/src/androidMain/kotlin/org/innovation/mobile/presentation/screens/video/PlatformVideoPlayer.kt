package org.innovation.mobile.presentation.screens.video

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import io.github.aakira.napier.Napier
import org.vosk.Model
import org.vosk.Recognizer
import java.io.FileInputStream
import java.io.IOException


@Composable
actual fun PlatformVideoPlayer(
    videoId: String,
    modifier: Modifier,
    onStateUpdate: (VideoPlayerEvent) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // Estado para almacenar la transcripción
    var transcription by remember { mutableStateOf("") }

    // Inicializar Vosk (cargar el modelo de idioma)
   /* val model = remember {
        try {
            Model("vosk-model-small-es") // Ruta al modelo de Vosk en español
        } catch (e: IOException) {
            Napier.e("Error al cargar el modelo de Vosk: ${e.message}")
            null
        }
    }
*/
    // Inicializar TextToSpeech
    val textToSpeech = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {

            } else {
                Napier.e("Error al inicializar TextToSpeech")
            }
        }
    }

    // Liberar recursos de TextToSpeech cuando el composable se desmonte
    DisposableEffect(Unit) {
        onDispose {
            textToSpeech.shutdown()
        }
    }

    AndroidView(
        factory = { ctx ->
            YouTubePlayerView(ctx).apply {
                // Vincula el ciclo de vida del reproductor al del componente
                lifecycleOwner.lifecycle.addObserver(this)

                // Inicializa el reproductor de YouTube
                addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        // Carga el video cuando el reproductor esté listo
                        youTubePlayer.loadVideo(videoId, 0f)
                    }

                    override fun onError(
                        youTubePlayer: YouTubePlayer,
                        error: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants.PlayerError
                    ) {
                        Napier.e("Error al cargar el video: ${error.name}")
                    }

                    override fun onCurrentSecond(youTubePlayer: YouTubePlayer, second: Float) {
                        // Obtén la transcripción para el segundo actual usando Vosk
  /*                      val currentTranscription = getTranscriptionForSecond(second, model)
                        transcription = currentTranscription

                        // Reproduce la transcripción usando TextToSpeech
                        if (currentTranscription.isNotEmpty()) {
                            textToSpeech.speak(
                                currentTranscription,
                                TextToSpeech.QUEUE_FLUSH,
                                null,
                                null
                            )
                        }
    */                }
                })
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
    )
}

// Función para obtener la transcripción usando Vosk
fun getTranscriptionForSecond(second: Float, model: Model?): String {
    if (model == null) return ""

    val recognizer = Recognizer(model, 16000.0f)
    val audioStream = FileInputStream("path/to/audio.wav") // Ruta al archivo de audio
    val buffer = ByteArray(4096)

    try {
        while (audioStream.read(buffer) != -1) {
            if (recognizer.acceptWaveForm(buffer, buffer.size)) {
                return recognizer.result // Devuelve la transcripción
            }
        }
        return recognizer.finalResult // Devuelve la transcripción final
    } catch (e: IOException) {
        Napier.e("Error al transcribir el audio: ${e.message}")
        return ""
    } finally {
        audioStream.close()
        recognizer.close()
    }
}