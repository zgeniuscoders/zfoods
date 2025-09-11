package cd.zgeniuscoders.zfoods.modules.onboarding.di

import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.OnBoardingViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val onBoardingModule = module {
    viewModelOf(::OnBoardingViewModel)
}