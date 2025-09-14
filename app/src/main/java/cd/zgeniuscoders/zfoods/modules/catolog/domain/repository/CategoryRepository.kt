package cd.zgeniuscoders.zfoods.modules.catolog.domain.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoriesDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoryDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {

    suspend fun getCategories(
        page: Int,
        perPage: Int
    ): Flow<NetworkResult<CategoriesDto, NetworkError>>

    suspend fun getCategory(id: Int): Flow<NetworkResult<CategoryDto, NetworkError>>

}