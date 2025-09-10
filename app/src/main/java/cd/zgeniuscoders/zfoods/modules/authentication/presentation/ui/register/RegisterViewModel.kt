package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cd.zgeniuscoders.zfoods.core.domain.enums.getMessage
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import cd.zgeniuscoders.zfoods.core.utils.onError
import cd.zgeniuscoders.zfoods.core.utils.onSuccess
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Register
import cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases.RegisterUsecase
import cd.zgeniuscoders.zfoods.modules.authentication.presentation.mappers.toRegisterUiErrors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    val registerUsecase: RegisterUsecase,
    val storageService: StorageService
) : ViewModel() {
    private val _state = MutableStateFlow(RegisterState())
    var state = _state
        .onStart {}
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            _state.value
        )

    fun onTriggerEvent(event: RegisterEvent) {
        when (event) {
            RegisterEvent.OnPullRefresh -> onRefresh()
            is RegisterEvent.OnEmailChange -> _state.update { it.copy(email = event.email) }
            is RegisterEvent.OnPasswordChange -> _state.update { it.copy(password = event.password) }
            RegisterEvent.OnRegister -> register()
            RegisterEvent.OnToggleShowPassword -> _state.update { it.copy(showPassword = !state.value.showPassword) }
            is RegisterEvent.OnConfirmationPasswordChange -> _state.update {
                it.copy(
                    confirmationPassword = event.password
                )
            }

            RegisterEvent.OnToggleShowConfirmationPassword -> _state.update { it.copy(showPassword = !state.value.showConfirmationPassword) }
            is RegisterEvent.OnUsernameChange -> _state.update {
                it.copy(username = event.username)
            }
        }
    }

    fun register() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, flashMessage = null, hasError = false, errors = null)
            }
            val data = Register(
                email = state.value.email,
                password = state.value.password,
                fullName = state.value.username
            )
            registerUsecase(data)
                .onEach { res ->

                    res.onError { error ->

                        val errorMessage = error.error.getMessage()
                        val errors = error.data?.toRegisterUiErrors()

                        _state.update {
                            it.copy(
                                flashMessage = errorMessage,
                                hasError = true,
                                errors = errors,
                                isLoading = false
                            )
                        }
                    }

                    res.onSuccess { success ->
                        saveToLocalStorage(success)
                    }

                    _state.update {
                        it.copy(isLoading = false)
                    }

                }
                .launchIn(viewModelScope)
        }
    }


    private fun saveToLocalStorage(token: String) {
        viewModelScope.launch {
            storageService.add(true, "authenticated")
            storageService.add(token, "token")
            _state.update {
                it.copy(isAuthenticated = true, isLoading = false)
            }
        }
    }

    fun onRefresh() {

    }
}