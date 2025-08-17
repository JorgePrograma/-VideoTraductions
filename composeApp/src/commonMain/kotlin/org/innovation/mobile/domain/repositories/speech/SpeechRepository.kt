package org.innovation.mobile.domain.repositories.speech

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse

interface SpeechRepository {
    fun recognizeAudio(audioFile: ByteArray): ResultResponse<String, DataError.Local>
}