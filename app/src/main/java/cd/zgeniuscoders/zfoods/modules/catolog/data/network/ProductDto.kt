package cd.zgeniuscoders.zfoods.modules.catolog.data.network

import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Category
import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Company
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val data: ProductDtoData,
)

@Serializable
data class ProductListDto(
    val data: List<ProductDtoData>,
)

@Serializable
data class ProductDtoData(
    val id: Int,
    val name: String,
    val companyId: Int,
    val description: String,
    val photo: String,
    val price: Double,
    val categoryId: Int,
    val category: Category? = null,
    val company: Company? = null,
)