package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.login

sealed interface LoginEvent {
    data object OnPullRefresh : LoginEvent

    data object OnLogin : LoginEvent

    data object OnToggleShowPassword : LoginEvent

    data class OnEmailChange(val email: String) : LoginEvent

    data class OnPasswordChange(val password: String) : LoginEvent
}