package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.login

import cd.zgeniuscoders.zfoods.core.presentation.models.FieldErrorUi

data class LoginState(
    val flashMessage: String? = null,
    val isLoading: Boolean = false,
    val hasError: Boolean = false,
    val isRefreshing: Boolean = false,
    val isAuthenticaed: Boolean = false,
    val showPassword: Boolean = false,
    val errors: List<FieldErrorUi>? = null,
    val email: String = "",
    val password: String = ""
)