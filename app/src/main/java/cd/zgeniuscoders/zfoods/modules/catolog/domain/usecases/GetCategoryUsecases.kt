package cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoryDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow

class GetCategoryUsecases(
    val service: CategoryRepository
) {
    suspend operator fun invoke(id: Int): Flow<NetworkResult<CategoryDto, NetworkError>> {
        return service.getCategory(id)
    }
}