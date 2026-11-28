package apodaca.saul.practicaautenticacionapodacas.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import apodaca.saul.practicaautenticacionapodacas.view.screens.LoginScreen
import apodaca.saul.practicaautenticacionapodacas.view.screens.MainScreen
import apodaca.saul.practicaautenticacionapodacas.view.screens.SignupScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun MyApp(
    innerPaddingValues: PaddingValues,
    auth: FirebaseAuth
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MainPage){
        composable<MainPage> {
            MainScreen(innerPaddingValues,
                onNavigateToLogin = { navController.navigate(Login) },
                onNavigateToSignUp = { navController.navigate(Signup) })
        }
        composable<Login> {
            LoginScreen(innerPaddingValues, auth,
                onNavigateToMain = {navController.navigate(MainPage)})
        }
        composable<Signup> {
            SignupScreen(innerPaddingValues, auth,
                onNavigateToMain = {navController.navigate(MainPage)},
                onNavigateToLogin = {navController.navigate(Login)})
        }
    }
}