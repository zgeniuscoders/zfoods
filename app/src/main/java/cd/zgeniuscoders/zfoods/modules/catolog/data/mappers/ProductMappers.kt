package cd.zgeniuscoders.zfoods.modules.catolog.data.mappers

import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.ProductListDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Product

fun ProductListDto.toProductModelList(): List<Product> {
    return data.map {
        Product(
            id = it.id,
            name = it.name,
            categoryId = it.categoryId,
            companyId = it.companyId,
            description = it.description,
            photo = it.photo,
            price = it.price,
            category = it.category,
            company = it.company
        )
    }
}

fun ProductDto.toProductModel(): Product {

    return Product(
        id = data.id,
        name = data.name,
        categoryId = data.categoryId,
        companyId = data.companyId,
        description = data.description,
        photo = data.photo,
        price = data.price,
        category = data.category,
        company = data.company
    )

}