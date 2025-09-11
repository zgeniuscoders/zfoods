package cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductUsecases(
    val service: ProductRepository
) {
    suspend operator fun invoke(id: Int): Flow<NetworkResult<ProductDto, NetworkError>> {
        return service.getProduct(id)
    }
}