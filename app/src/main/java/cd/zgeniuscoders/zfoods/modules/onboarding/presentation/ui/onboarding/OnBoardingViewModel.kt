package cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OnBoardingViewModel(
    private val storageService: StorageService
) : ViewModel() {
    private val _state = MutableStateFlow(OnBoardingState())
    var state = _state
        .onStart {}
        .stateIn(
            viewModelScope,
            SharingStarted.Eagerly,
            _state.value
        )

    fun onTriggerEvent(event: OnBoardingEvent) {
        when (event) {
            OnBoardingEvent.OnPullRefresh -> onRefresh()
            OnBoardingEvent.OnNextButtonStepClick -> _state.update { it.copy(currentStep = it.currentStep + 1) }
            OnBoardingEvent.OnPreviousStepClick -> _state.update { it.copy(currentStep = it.currentStep - 1) }
            OnBoardingEvent.OnStepperFinish -> onCompletedStep()
        }
    }

    private fun onCompletedStep() {
        viewModelScope.launch {
            storageService.add(true, "onboarding_completed")
            _state.update { it.copy(isStepperCompleted = true) }
        }
    }

    fun onRefresh() {

    }
}