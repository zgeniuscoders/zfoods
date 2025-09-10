package cd.zgeniuscoders.zfoods

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import cd.zgeniuscoders.zfoods.core.domain.services.StorageService
import cd.zgeniuscoders.zfoods.core.navigation.Screen
import cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.login.LoginPage
import cd.zgeniuscoders.zfoods.modules.authentication.presentation.ui.register.RegisterPage
import cd.zgeniuscoders.zfoods.ui.theme.ZfoodsTheme
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val storageService: StorageService = koinInject<StorageService>()

            val splashScreen = installSplashScreen()

            val navController = rememberNavController()
            val snackbarHostState = remember { SnackbarHostState() }

            var keepConditionScreen by remember { mutableStateOf(true) }
            var isAuthenticated by remember { mutableStateOf(true) }

            splashScreen.setKeepOnScreenCondition {
                keepConditionScreen
            }

            LaunchedEffect(Unit) {
                storageService.getBoolean("authenticated")
                    .collect {
                        isAuthenticated = it
                        keepConditionScreen = false
                    }
            }

            val startDestinationScreen: Screen = if (isAuthenticated) {
                Screen.MainScreen
            } else {
                Screen.AuthScreen
            }

            ZfoodsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = startDestinationScreen,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        navigation<Screen.MainScreen>(startDestination = Screen.Home) {
                            composable<Screen.Home> {
                                Text("hello world")
                            }
                        }
                        navigation<Screen.AuthScreen>(startDestination = Screen.Login) {
                            composable<Screen.Login> {
                                LoginPage(
                                    navController = navController,
                                    snackbarHostState = snackbarHostState,
                                )
                            }
                            composable<Screen.Register> {
                                RegisterPage(
                                    navController = navController,
                                    snackbarHostState = snackbarHostState,
                                )
                            }
                        }
                    }
                }
            }

        }
    }
}

