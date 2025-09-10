package cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import cd.zgeniuscoders.zfoods.core.navigation.Screen
import cd.zgeniuscoders.zfoods.core.presentation.components.ZButton
import cd.zgeniuscoders.zfoods.core.presentation.components.ZHorizontalDividerText
import cd.zgeniuscoders.zfoods.core.presentation.components.ZSizeBox
import cd.zgeniuscoders.zfoods.core.presentation.components.ZTextField
import cd.zgeniuscoders.zfoods.core.presentation.mappers.hasFieldError
import cd.zgeniuscoders.zfoods.ui.theme.ZfoodsTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun RegisterPage(navController: NavController, snackbarHostState: SnackbarHostState) {
    val vm = koinViewModel<RegisterViewModel>()
    val state by vm.state.collectAsState()
    val onEvent = vm::onTriggerEvent

    LaunchedEffect(state.hasError) {
        if (state.hasError && state.flashMessage != null) {
            snackbarHostState.showSnackbar(state.flashMessage ?: "Une erreur s'est produite")
        }
    }

    LaunchedEffect(state.isAuthenticated) {
        if (state.isAuthenticated) {
            navController.navigate(Screen.MainScreen) {
                popUpTo(Screen.AuthScreen) { inclusive = true }
            }
        }
    }

    RegisterBody(navController, snackbarHostState, state, onEvent)
}

@Composable
fun RegisterBody(
    navController: NavController,
    snackbarHostState: SnackbarHostState,
    state: RegisterState,
    onEvent: (RegisterEvent) -> Unit
) {
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }) { innerP ->
        Column(
            modifier = Modifier
                .padding(innerP)
                .padding(horizontal = 10.dp)
        ) {
            ZSizeBox(height = 40.dp)
            Text("Inscription", fontSize = 34.sp, fontWeight = FontWeight.Bold)

            ZSizeBox()
            ZTextField(
                placeholder = { Text("Email") },
                value = state.email,
                onValueChange = { onEvent(RegisterEvent.OnEmailChange(it)) },
                keyboardType = KeyboardType.Email,
                isError = state.errors?.hasFieldError("email") != null,
                errorMessage = state.errors?.hasFieldError("email")?.message
            )

            ZSizeBox()
            ZTextField(
                placeholder = { Text("Nom d'utilisateur") },
                value = state.email,
                onValueChange = { onEvent(RegisterEvent.OnUsernameChange(it)) },
                isError = state.errors?.hasFieldError("fullName") != null,
                errorMessage = state.errors?.hasFieldError("fullName")?.message
            )

            ZSizeBox()
            ZTextField(
                placeholder = { Text("Mot de passe") },
                value = state.password,
                onValueChange = { onEvent(RegisterEvent.OnPasswordChange(it)) },
                keyboardType = KeyboardType.Password,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onEvent(RegisterEvent.OnToggleShowPassword)
                        }) {
                        when (state.showPassword) {
                            true -> Icon(
                                Icons.Filled.RemoveRedEye,
                                contentDescription = "hidden password button"
                            )

                            false -> Icon(
                                Icons.Filled.RemoveRedEye,
                                contentDescription = "show password button"
                            )
                        }
                    }
                },
                isPasswordFiled = !state.showPassword,
                isError = state.errors?.hasFieldError("password") != null,
                errorMessage = state.errors?.hasFieldError("password")?.message
            )

            ZSizeBox()
            ZTextField(
                placeholder = { Text("Confirmer le mot de passe") },
                value = state.confirmationPassword,
                onValueChange = { onEvent(RegisterEvent.OnConfirmationPasswordChange(it)) },
                keyboardType = KeyboardType.Password,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onEvent(RegisterEvent.OnToggleShowConfirmationPassword)
                        }) {
                        when (state.showConfirmationPassword) {
                            true -> Icon(
                                Icons.Filled.RemoveRedEye,
                                contentDescription = "hidden password button"
                            )

                            false -> Icon(
                                Icons.Filled.RemoveRedEye,
                                contentDescription = "show password button"
                            )
                        }
                    }
                },
                isPasswordFiled = !state.showConfirmationPassword,
                isError = state.errors?.hasFieldError("confirmationPassword") != null,
                errorMessage = state.errors?.hasFieldError("confirmationPassword")?.message
            )

            ZSizeBox()
            ZButton(
                enabled = !state.isLoading,
                modifier = Modifier.height(45.dp), onClick = {
                    onEvent(RegisterEvent.OnRegister)
                }, content = {
                    if (state.isLoading) {
                        CircularProgressIndicator()
                    } else {
                        Text("S'inscrire")
                    }
                })

            ZSizeBox(height = 15.dp)
            ZHorizontalDividerText("ou continuer avec")

            ZSizeBox()
            ZButton(
                content = {
                    Text("Continuer avec google")
                },
                onClick = {}, modifier = Modifier.height(45.dp),
            )
        }
    }
}

@Preview
@Composable
private fun LoginPreview() {
    ZfoodsTheme {
        RegisterBody(
            rememberNavController(),
            SnackbarHostState(),
            RegisterState(),
        ) {}
    }
}