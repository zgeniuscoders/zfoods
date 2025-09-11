package cd.zgeniuscoders.zfoods.modules.catolog.data.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.remote.ProductApi
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.ProductRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class ProductRepositoryImpl(
    val client: ProductApi
) : ProductRepository {
    override suspend fun getProducts(
        page: Int,
        perPage: Int
    ): Flow<NetworkResult<ProductListDto, NetworkError>> = callbackFlow {
        val res = client.getProducts(page, perPage)
        when (res) {
            is NetworkResult.Error -> trySend(
                NetworkResult.Error(res.error)
            )

            is NetworkResult.Success -> trySend(
                NetworkResult.Success(res.data)
            )
        }

        awaitClose()
    }

    override suspend fun getProduct(id: Int): Flow<NetworkResult<ProductDto, NetworkError>> =
        callbackFlow {
            val res = client.getProduct(id)
            when (res) {
                is NetworkResult.Error -> trySend(
                    NetworkResult.Error(res.error)
                )

                is NetworkResult.Success -> trySend(
                    NetworkResult.Success(res.data)
                )
            }

            awaitClose()
        }
}