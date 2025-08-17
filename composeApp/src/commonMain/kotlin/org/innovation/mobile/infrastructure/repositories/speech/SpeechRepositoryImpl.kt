package org.innovation.mobile.infrastructure.repositories.speech

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse
import org.innovation.mobile.domain.repositories.speech.SpeechRepository
import org.innovation.mobile.infrastructure.datasources.speech.SpeechDatasource

class SpeechRepositoryImpl(
    private val datasource: SpeechDatasource,
) : SpeechRepository {

    override fun recognizeAudio(audioFile: ByteArray): ResultResponse<String, DataError.Local> {
        return datasource.recognizeAudio(audioFile = audioFile)
    }

}