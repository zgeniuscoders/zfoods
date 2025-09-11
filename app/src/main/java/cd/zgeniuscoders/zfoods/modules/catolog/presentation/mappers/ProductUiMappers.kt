package cd.zgeniuscoders.zfoods.modules.catolog.presentation.mappers

import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Product
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.models.ProductUi

fun List<Product>.toProductListUi(): List<ProductUi> {
    return map {
        ProductUi(
            id = it.id,
            name = it.name,
            price = "${it.price} $",
            photo = it.photo,
            description = it.description,
            categoryName = it.category?.name ?: "",
            companyName = it.company?.name ?: ""
        )
    }
}