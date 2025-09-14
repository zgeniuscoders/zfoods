package cd.zgeniuscoders.zfoods.modules.catolog.data.repository

import cd.zgeniuscoders.zfoods.core.domain.enums.NetworkError
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoriesDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoryDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.remote.CategoryApi
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.CategoryRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class CategoryRepositoryImpl(
    val client: CategoryApi
) : CategoryRepository {
    override suspend fun getCategories(
        page: Int,
        perPage: Int
    ): Flow<NetworkResult<CategoriesDto, NetworkError>> = callbackFlow {
        val res = client.getCategories(page, perPage)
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

    override suspend fun getCategory(id: Int): Flow<NetworkResult<CategoryDto, NetworkError>> =
        callbackFlow {
            val res = client.getCategory(id)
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