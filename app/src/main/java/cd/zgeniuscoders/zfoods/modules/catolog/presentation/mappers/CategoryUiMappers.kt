package cd.zgeniuscoders.zfoods.modules.catolog.presentation.mappers

import cd.zgeniuscoders.zfoods.core.utils.UrlUtils
import cd.zgeniuscoders.zfoods.modules.catolog.domain.models.Category
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.models.CategoryUi

fun List<Category>.toCategoryListUi(): List<CategoryUi> {
    return map {
        CategoryUi(
            id = it.id,
            name = it.name,
            photo = UrlUtils.storageUrl(it.photo),
        )
    }
}