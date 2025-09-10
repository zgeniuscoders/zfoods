package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.register

import cd.zgeniuscoders.zfoods.core.presentation.models.FieldErrorUi

data class RegisterState(
    val flashMessage: String? = null,
    val isLoading: Boolean = false,
    val hasError: Boolean = false,
    val isRefreshing: Boolean = false,
    val isAuthenticated: Boolean = false,
    val showPassword: Boolean = false,
    val showConfirmationPassword: Boolean = false,
    val errors: List<FieldErrorUi>? = null,
    val email: String = "",
    val username: String = "",
    val password: String = "",
    val confirmationPassword: String = ""
)