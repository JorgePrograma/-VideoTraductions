package org.innovation.mobile.core.errors

sealed interface ResultResponse<out D, out E : ErrorResponse> {
    data class Success<out D>(val data: D) : ResultResponse<D, Nothing>
    data class Error<out E : ErrorResponse>(val error: E) :
        ResultResponse<Nothing, E>
}

inline fun <T, E : ErrorResponse, R> ResultResponse<T, E>.map(map: (T) -> R): ResultResponse<R, E> {
    return when (this) {
        is ResultResponse.Error -> ResultResponse.Error(error)
        is ResultResponse.Success -> ResultResponse.Success(map(data))
    }
}

fun <T, E : ErrorResponse> ResultResponse<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map { }
}

inline fun <T, E : ErrorResponse> ResultResponse<T, E>.onSuccess(action: (T) -> Unit): ResultResponse<T, E> {
    return when (this) {
        is ResultResponse.Error -> this
        is ResultResponse.Success -> {
            action(data)
            this
        }
    }
}

inline fun <T, E : ErrorResponse> ResultResponse<T, E>.onError(action: (E) -> Unit): ResultResponse<T, E> {
    return when (this) {
        is ResultResponse.Error -> {
            action(error)
            this
        }

        is ResultResponse.Success -> this
    }
}

typealias EmptyResult<E> = ResultResponse<Unit, E>