package org.innovation.mobile.infrastructure.datasources.speech

import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
expect class SpeechDatasource {
    fun recognizeAudio(audioFile: ByteArray): ResultResponse<String, DataError.Local>
}