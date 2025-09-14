package cd.zgeniuscoders.zfoods.modules.catolog.data.remote

import android.util.Log
import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.core.utils.UrlUtils
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoriesDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoryDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException

class CategoryApi(
    val client: HttpClient
) {

    suspend fun getCategories(page: Int, perPage: Int): NetworkResult<CategoriesDto, NetworkError> {
        return try {
            val res = client.get(UrlUtils.url("categories")) {
                parameter("page", page)
                parameter("perPage", perPage)
            }

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<CategoriesDto>())
                in 500..599 -> NetworkResult.Error(NetworkError.INTERNAL_SERVER_ERROR)
                else -> NetworkResult.Error(NetworkError.NO_INTERNET)
            }

        } catch (e: UnresolvedAddressException) {
            return NetworkResult.Error(NetworkError.UNRESOLVED_ADDRESS)
        } catch (e: SerializationException) {
            return NetworkResult.Error(NetworkError.SERIALIZATION_ERROR)
        } catch (e: Exception) {
            Log.e("Exception", e.toString())
            return NetworkResult.Error(NetworkError.NO_INTERNET)
        }
    }

    suspend fun getCategory(id: Int): NetworkResult<CategoryDto, NetworkError> {
        return try {
            val res = client.get(UrlUtils.url("categories/${id}"))

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<CategoryDto>())
                in 500..599 -> NetworkResult.Error(NetworkError.INTERNAL_SERVER_ERROR)
                else -> NetworkResult.Error(NetworkError.NO_INTERNET)
            }

        } catch (e: UnresolvedAddressException) {
            return NetworkResult.Error(NetworkError.UNRESOLVED_ADDRESS)
        } catch (e: SerializationException) {
            return NetworkResult.Error(NetworkError.SERIALIZATION_ERROR)
        } catch (e: Exception) {
            return NetworkResult.Error(NetworkError.NO_INTERNET)
        }
    }

}