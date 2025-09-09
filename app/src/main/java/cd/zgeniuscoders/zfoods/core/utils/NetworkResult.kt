package cd.zgeniuscoders.zfoods.core.utils


sealed interface NetworkResult<out D, out E> {
    data class Success<out D>(val data: D) : NetworkResult<D, Nothing>
    data class Error<out E, out D>(val error: E, val data: D? = null) : NetworkResult<D, E>
}

inline fun <T, E : Error, R> NetworkResult<T, E>.map(map: (T) -> R): NetworkResult<R, E> {
    return when (this) {
        is NetworkResult.Error -> NetworkResult.Error(error)
        is NetworkResult.Success -> NetworkResult.Success(map(data))
    }
}

fun <T, E : Error> NetworkResult<T, E>.asEmptyDataResult(): EmptyResource<E> {
    return map {}
}

fun <T, E : Error> NetworkResult<T, E>.onSuccess(action: (T) -> Unit): NetworkResult<T, E> {
    return when (this) {
        is NetworkResult.Error -> this
        is NetworkResult.Success -> {
            action(data)
            this
        }
    }
}

fun <T, E : Error> NetworkResult<T, E>.onError(action: (E) -> Unit): NetworkResult<T, E> {
    return when (this) {
        is NetworkResult.Error -> {
            action(error)
            this
        }

        is NetworkResult.Success -> this
    }
}

typealias EmptyResource<E> = NetworkResult<Unit, E>