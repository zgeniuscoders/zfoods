package cd.zgeniuscoders.zfoods.modules.catolog.data.mappers

import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoriesDto
import cd.zgeniuscoders.zfoods.modules.catolog.data.network.CategoryDto
import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Category

fun CategoriesDto.toCategoryModelList(): List<Category> {
    return data.map {
        Category(
            id = it.id,
            name = it.name,
            photo = it.photo,
        )
    }
}

fun CategoryDto.toCategoryModel(): Category {

    return Category(
        id = id,
        name = name,
        photo = photo,
    )

}