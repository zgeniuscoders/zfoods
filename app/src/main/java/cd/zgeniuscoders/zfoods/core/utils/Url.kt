package cd.zgeniuscoders.zfoods.core.utils

const val BASE_URI = "http://127.0.0.1"

object UrlUtils {
    fun url(path: String): String {
        return "$BASE_URI/api/$path"
    }
}