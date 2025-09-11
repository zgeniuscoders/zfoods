package cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import cd.zgeniuscoders.zfoods.core.navigation.Screen
import cd.zgeniuscoders.zfoods.core.presentation.components.ZSizeBox
import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components.DiscoverRestaurants
import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components.GetStarted
import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components.LiveTracking
import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components.QuickOrder
import cd.zgeniuscoders.zfoods.modules.onboarding.presentation.ui.onboarding.components.Welcome
import cd.zgeniuscoders.zfoods.ui.theme.ZfoodsTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun OnBoardingPage(navController: NavController) {
    val vm = koinViewModel<OnBoardingViewModel>()
    val onEvent = vm::onTriggerEvent
    val state by vm.state.collectAsState()

    LaunchedEffect(state.isStepperCompleted) {
        if (state.isStepperCompleted) {
            navController.navigate(Screen.AuthScreen) {
                popUpTo(Screen.OnBoardingScreen) { inclusive = true }
            }
        }
    }

    OnBoardingBody(
        state,
        onEvent
    )
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun OnBoardingBody(state: OnBoardingState, onEvent: (OnBoardingEvent) -> Unit) {
    Scaffold { innerP ->
        Column(
            modifier = Modifier
                .padding(vertical = innerP.calculateTopPadding())
                .padding(horizontal = 10.dp)
        ) {
            ZSizeBox(height = 60.dp)

            AnimatedContent(
                targetState = state.currentStep,
                transitionSpec = {
                    slideInHorizontally(
                        initialOffsetX = { fullWidth -> fullWidth }
                    ) + fadeIn(animationSpec = tween(300)) with
                            slideOutHorizontally(
                                targetOffsetX = { fullWidth -> -fullWidth }
                            ) + fadeOut(animationSpec = tween(300))
                }, label = ""
            ) { step ->
                when (step) {
                    0 -> Welcome()
                    1 -> DiscoverRestaurants()
                    2 -> QuickOrder()
                    3 -> LiveTracking()
                    4 -> GetStarted()
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (state.currentStep > 0) {
                    OutlinedButton(onClick = {
                        onEvent(OnBoardingEvent.OnPreviousStepClick)
                    }
                    ) {
                        Text("Precedent")
                    }
                }


                Button(
                    onClick = {
                        if (state.currentStep >= 4) {
                            onEvent(OnBoardingEvent.OnStepperFinish)
                        } else {
                            onEvent(OnBoardingEvent.OnNextButtonStepClick)
                        }
                    },
                ) {
                    if (state.currentStep >= 4) {
                        Text("Terminer")
                    } else {
                        Text("Suivant")
                    }
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
private fun OnBoardingPreview() {
    ZfoodsTheme {
        OnBoardingBody(OnBoardingState()) {}
    }
}