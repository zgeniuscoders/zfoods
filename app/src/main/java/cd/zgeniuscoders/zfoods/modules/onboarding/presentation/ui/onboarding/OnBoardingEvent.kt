package cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding

sealed interface OnBoardingEvent {
    data object OnPullRefresh : OnBoardingEvent
    data object OnPreviousStepClick: OnBoardingEvent
    data object OnNextButtonStepClick: OnBoardingEvent
    data object OnStepperFinish: OnBoardingEvent
}