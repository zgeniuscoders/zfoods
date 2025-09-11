package cd.zgeniuscoders.zfoods.modules.catolog.domain.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    suspend fun getProducts(
        page: Int,
        perPage: Int
    ): Flow<NetworkResult<ProductListDto, NetworkError>>

    suspend fun getProduct(id: Int): Flow<NetworkResult<ProductDto, NetworkError>>

}