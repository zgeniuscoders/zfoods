package cd.zgeniuscoders.zfoods.modules.authentication.di

import cd.zgeniuscoders.zfoods.modules.authentication.data.remote.AuthenticationApi
import cd.zgeniuscoders.zfoods.modules.authentication.data.repository.AuthenticationRepositoryImpl
import cd.zgeniuscoders.zfoods.modules.authentication.domains.repository.AuthenticationRepository
import cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases.LoginUsecase
import cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.login.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authModule = module {

    single {
        AuthenticationApi(get())
    }

    single<AuthenticationRepository> {
        AuthenticationRepositoryImpl(get())
    }

    single {
        LoginUsecase(get())
    }

    viewModelOf(::LoginViewModel)
}