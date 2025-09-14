package cd.zgeniuscoders.zfoods.modules.catolog.data.network

import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Product
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    val id: Int,
    val name: String,
    val photo: String,
    val products: List<Product>? = null,
)

@Serializable
data class CategoriesDto(
    val data: List<CategoryDto>,
)