package org.innovation.mobile.core.http

import io.github.aakira.napier.Napier
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.util.network.UnresolvedAddressException
import org.innovation.mobile.core.errors.DataError
import org.innovation.mobile.core.errors.ResultResponse


suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): ResultResponse<T, DataError.Remote> {
    Napier.i("info entro a buscar video resultado es ")
    val response = try {
        execute().also { httpResponse ->
            Napier.d("Contenido: ${httpResponse.bodyAsText()}")
        }
    } catch (e: SocketTimeoutException) {
        Napier.e("Error: Timeout de la solicitud", e)
        return ResultResponse.Error(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: UnresolvedAddressException) {
        Napier.e("Error: No hay conexión a Internet", e)
        return ResultResponse.Error(DataError.Remote.NO_INTERNET)
    } catch (e: Exception) {
        Napier.e("Error desconocido: ${e.message}", e)
        return ResultResponse.Error(DataError.Remote.UNKNOWN)
    }

    return responseToResult(response)
}


suspend inline fun <reified T> responseToResult(response: HttpResponse): ResultResponse<T, DataError.Remote> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                ResultResponse.Success(response.body<T>())
            } catch (e: NoTransformationFoundException) {
                ResultResponse.Error(DataError.Remote.SERIALIZATION)
            }
        }

        408 -> ResultResponse.Error(DataError.Remote.REQUEST_TIMEOUT)
        429 -> ResultResponse.Error(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> ResultResponse.Error(DataError.Remote.SERVER)
        else -> ResultResponse.Error(DataError.Remote.UNKNOWN)
    }
}