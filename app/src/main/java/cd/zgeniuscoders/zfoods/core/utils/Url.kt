package cd.zgeniuscoders.zfoods.core.utils

import cd.zgeniuscoders.zfoods.BuildConfig

const val BASE_URI = BuildConfig.BASE_URL

object UrlUtils {
    fun url(path: String): String {
        return BASE_URI + "v1/api/$path"
    }

    fun storageUrl(path: String): String {
        return BASE_URI + "uploads/$path"
    }
}

