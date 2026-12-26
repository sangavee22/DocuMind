package com.documind.app.presentation.auth.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.documind.app.presentation.forgotpassword.ForgotPasswordScreen
import com.documind.app.presentation.login.LoginScreen
import com.documind.app.presentation.register.RegisterScreen


@Composable
fun AuthNavHost() {

    // Creates and remembers the navigation controller.
    // It manages the back stack and screen transitions.
    val navController = rememberNavController()

    // Defines all authentication destinations.
    NavHost(
        navController = navController,
        startDestination = AuthRoutes.LOGIN
    ) {

        // Login destination.
        composable(AuthRoutes.LOGIN) {

            LoginScreen(

                onRegisterClick = {

                    navController.navigate(AuthRoutes.REGISTER)
                },

                onForgotPasswordClick = {

                    navController.navigate(AuthRoutes.FORGOT_PASSWORD)
                }
            )
        }

        // Registration destination.
        composable(AuthRoutes.REGISTER) {

            RegisterScreen(

                onLoginClick = {

                    // Return to Login and remove Registration
                    // from the back stack.
                    navController.popBackStack()
                }
            )
        }

        // Forgot Password destination.
        composable(AuthRoutes.FORGOT_PASSWORD) {

            ForgotPasswordScreen(

                onBackToLogin = {

                    navController.popBackStack()
                }
            )
        }
    }
}
