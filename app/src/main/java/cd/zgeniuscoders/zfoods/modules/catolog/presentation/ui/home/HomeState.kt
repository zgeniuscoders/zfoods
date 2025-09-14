package cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home

import cd.zgeniuscoders.zfoods.modules.catolog.presentation.models.ProductUi

data class HomeState(
    val flashMessage: String? = null,
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val products: List<ProductUi> = emptyList(),
    val search: String = ""
)