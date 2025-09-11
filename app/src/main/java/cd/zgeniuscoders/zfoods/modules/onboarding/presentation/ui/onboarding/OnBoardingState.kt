package cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding

data class OnBoardingState(
    val flashMessage: String? = null,
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isStepperCompleted: Boolean = false,
    var currentStep: Int = 0,
    val totalStep: Int = 4,
)