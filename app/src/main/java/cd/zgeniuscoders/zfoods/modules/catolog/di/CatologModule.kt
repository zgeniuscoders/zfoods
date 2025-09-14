package cd.zgeniuscoders.zfoods.modules.catolog.di

import cd.zgeniuscoders.zfoods.modules.catolog.data.remote.CategoryApi
import cd.zgeniuscoders.zfoods.modules.catolog.data.remote.ProductApi
import cd.zgeniuscoders.zfoods.modules.catolog.data.repository.CategoryRepositoryImpl
import cd.zgeniuscoders.zfoods.modules.catolog.data.repository.ProductRepositoryImpl
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.CategoryRepository
import cd.zgeniuscoders.zfoods.modules.catolog.domain.repository.ProductRepository
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetCategoriesUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetCategoryUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetProductUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.domain.usecases.GetProductsUsecases
import cd.zgeniuscoders.zfoods.modules.catolog.presentation.ui.home.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val catalogModule = module {

    single {
        ProductApi(get())
    }
    single {
        CategoryApi(get())
    }

    single<ProductRepository> {
        ProductRepositoryImpl(get())
    }
    single<CategoryRepository> {
        CategoryRepositoryImpl(get())
    }

    single {
        GetProductsUsecases(get())
    }
    single {
        GetProductUsecases(get())
    }
    single {
        GetCategoryUsecases(get())
    }
    single {
        GetCategoriesUsecases(get())
    }

    viewModelOf(::HomeViewModel)
}