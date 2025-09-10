package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.register

sealed interface RegisterEvent {
    data object OnPullRefresh : RegisterEvent

    data object OnRegister : RegisterEvent

    data object OnToggleShowPassword : RegisterEvent

    data object OnToggleShowConfirmationPassword : RegisterEvent
    data class OnEmailChange(val email: String) : RegisterEvent

    data class OnUsernameChange(val username: String) : RegisterEvent
    data class OnPasswordChange(val password: String) : RegisterEvent
    data class OnConfirmationPasswordChange(val password: String) : RegisterEvent
}