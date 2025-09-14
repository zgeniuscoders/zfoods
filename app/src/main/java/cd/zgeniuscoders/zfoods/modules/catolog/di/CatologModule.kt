package cd.zgeniuscoders.zfoods.modules.catolog.di

import cd.zgeniuscoders.zfoods.modules.catolog.data.remote.ProductApi
import cd.zgeniuscoders.zfoods.modules.catolog.data.repository.ProductRepositoryImpl
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.ProductRepository
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetProductUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetProductsUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val catalogModule = module {

    single {
        ProductApi(get())
    }

    single<ProductRepository> {
        ProductRepositoryImpl(get())
    }

    single {
        GetProductsUsecases(get())
    }

    single {
        GetProductUsecases(get())
    }

    viewModelOf(::HomeViewModel)
}