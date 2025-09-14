package cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cd.zgeniuscoders.zfoods.core.domain.enums.getMessage
import cd.zgeniuscoders.zfoods.core.utils.NetworkResult
import cd.zgeniuscoders.zfoods.modules.catolog.data.mappers.toCategoryModelList
import cd.zgeniuscoders.zfoods.modules.catolog.data.mappers.toProductModel
import cd.zgeniuscoders.zfoods.modules.catolog.data.mappers.toProductModelList
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetCategoriesUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetProductsUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.mappers.toCategoryListUi
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.mappers.toProductListUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    val getProductsUsecases: GetProductsUsecases,
    val getCategoriesUsecases: GetCategoriesUsecases
) : ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    var state = _state
        .onStart {
            getCategories()
            getProducts()
        }
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            _state.value
        )

    fun onTriggerEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.OnPullRefresh -> onRefresh()
        }
    }

    fun getProducts() {
        viewModelScope.launch {

            _state.update { it.copy(isLoading = true, flashMessage = null) }

            getProductsUsecases.invoke(1, 10)
                .onEach { res ->

                    when (res) {
                        is NetworkResult.Error -> {
                            val errorMessage = res.error.getMessage()
                            _state.update { it.copy(flashMessage = errorMessage) }
                        }

                        is NetworkResult.Success -> {
                            val data = res.data.toProductModelList().toProductListUi()
                            _state.update {
                                it.copy(products = data)
                            }
                        }
                    }

                    _state.update { it.copy(isLoading = false) }

                }
                .launchIn(viewModelScope)
        }
    }

    fun getCategories() {
        viewModelScope.launch {

            _state.update { it.copy(isLoading = true, flashMessage = null) }

            getCategoriesUsecases.invoke(1, 10)
                .onEach { res ->

                    when (res) {
                        is NetworkResult.Error -> {
                            val errorMessage = res.error.getMessage()
                            _state.update { it.copy(flashMessage = errorMessage) }
                        }

                        is NetworkResult.Success -> {
                            val data = res.data.toCategoryModelList().toCategoryListUi()
                            _state.update {
                                it.copy(categories = data)
                            }
                        }
                    }

                    _state.update { it.copy(isLoading = false) }

                }
                .launchIn(viewModelScope)
        }
    }

    fun onRefresh() {

    }
}