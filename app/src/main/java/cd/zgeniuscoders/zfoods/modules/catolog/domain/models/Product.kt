package cd.zgeniuscoders.zfoods.modules.catolog.domain.models

data class Product(
    val id: Int,
    val name: String,
    val companyId: Int,
    val description: String,
    val photo: String,
    val price: Double,
    val categoryId: Int,
    val category: Category?,
    val company: Company?
)
