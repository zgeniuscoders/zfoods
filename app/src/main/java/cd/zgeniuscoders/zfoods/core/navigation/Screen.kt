package cd.zgeniuscoders.zfoods.core.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen {
    @Serializable
    object MainScreen : Screen

    @Serializable
    object OnBoardingScreen : Screen

    @Serializable
    object OnBoarding : Screen

    @Serializable
    object AuthScreen : Screen

    @Serializable
    object Home : Screen

    @Serializable
    object Login : Screen

    @Serializable
    object Register : Screen
}
