package cd.zgeniuscoders.zfoods.core.enums

import cd.zgeniuscoders.zfoods.core.utils.Error

enum class NetworkError : Error {
    UNAUTHORIZE,
    CONFLICT,
    REQUEST_TIMEOUT,
    PAYLOAD_TOO_LARGE,
    UNPROCESSING,
    INTERNAL_SERVER_ERROR,
    FORBIDDEN,
    NO_INTERNET
}

fun NetworkError.getMessage(): String {
    return when (this) {
        NetworkError.UNAUTHORIZE -> ""
        NetworkError.CONFLICT -> ""
        NetworkError.REQUEST_TIMEOUT -> ""
        NetworkError.PAYLOAD_TOO_LARGE -> ""
        NetworkError.UNPROCESSING -> ""
        NetworkError.INTERNAL_SERVER_ERROR -> ""
        NetworkError.FORBIDDEN -> ""
        NetworkError.NO_INTERNET -> ""
    }
}