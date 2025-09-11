package cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductsUsecases(
    val service: ProductRepository
) {
    suspend operator fun invoke(
        page: Int = 1,
        perPage: Int = 10
    ): Flow<NetworkResult<ProductListDto, NetworkError>> {
        return service.getProducts(page, perPage)
    }
}