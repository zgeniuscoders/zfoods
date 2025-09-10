package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cd.zgeniuscoders.zfoods.core.domain.enums.getMessage
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import cd.zgeniuscoders.zfoods.core.utils.onError
import cd.zgeniuscoders.zfoods.core.utils.onSuccess
import cd.zgeniuscoders.zfoods.modules.authentication.domains.models.Login
import cd.zgeniuscoders.zfoods.modules.authentication.domains.usecases.LoginUsecase
import cd.zgeniuscoders.zfoods.modules.authentication.presentation.mappers.toLoginUiErrors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    val loginUsecase: LoginUsecase,
    val storageService: StorageService
) : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    var state = _state
        .onStart {}
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            _state.value
        )

    fun onTriggerEvent(event: LoginEvent) {
        when (event) {
            LoginEvent.OnPullRefresh -> onRefresh()
            is LoginEvent.OnEmailChange -> _state.update { it.copy(email = event.email) }
            is LoginEvent.OnPasswordChange -> _state.update { it.copy(password = event.password) }
            LoginEvent.OnLogin -> login()
            LoginEvent.OnToggleShowPassword -> _state.update { it.copy(showPassword = !state.value.showPassword) }
        }
    }

    fun login() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, flashMessage = null, hasError = false, errors = null)
            }
            val data = Login(email = state.value.email, password = state.value.password)
            loginUsecase(data)
                .onEach { res ->

                    res.onError { error ->

                        val errorMessage = error.error.getMessage()
                        val errors = error.data?.toLoginUiErrors()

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
                it.copy(isAuthenticaed = true, isLoading = false)
            }
        }
    }

    fun onRefresh() {

    }
}