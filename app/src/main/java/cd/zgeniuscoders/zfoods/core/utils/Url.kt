package cd.zgeniuscoders.zfoods.core.utils

import cd.zgeniuscoders.zfoods.BuildConfig

const val BASE_URI = BuildConfig.BASE_URL

object UrlUtils {
    fun url(path: String): String {
        return BASE_URI + "api/$path"
    }
}