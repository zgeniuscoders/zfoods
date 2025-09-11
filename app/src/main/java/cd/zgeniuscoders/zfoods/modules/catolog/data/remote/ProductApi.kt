package cd.zgeniuscoders.zfoods.modules.catolog.data.remote

import android.util.Log
import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.core.utils.UrlUtils
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException

class ProductApi(
    val client: HttpClient
) {

    suspend fun getProducts(page: Int, perPage: Int): NetworkResult<ProductListDto, NetworkError> {
        return try {
            val res = client.get(UrlUtils.url("products")) {
                parameter("page", page)
                parameter("perPage", perPage)
            }

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<ProductListDto>())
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

    suspend fun getProduct(id: Int): NetworkResult<ProductDto, NetworkError> {
        return try {
            val res = client.get(UrlUtils.url("products/${id}"))

            when (res.status.value) {
                in 200..299 -> NetworkResult.Success(res.body<ProductDto>())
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