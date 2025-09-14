package cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoriesDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow

class GetCategoriesUsecases(
    val service: CategoryRepository
) {
    suspend operator fun invoke(
        page: Int = 1,
        perPage: Int = 10
    ): Flow<NetworkResult<CategoriesDto, NetworkError>> {
        return service.getCategories(page, perPage)
    }
}