package com.example.duocita.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.view.ChatScreen
import com.example.duocita.view.LoginScreen
import com.example.duocita.view.RegisterScreen
import com.example.duocita.view.profile.ProfileScreen
import com.example.duocita.view.screen.MainScreen
import com.example.duocita.view.screen.profileCreation.ProfileNameScreen2
import com.example.duocita.view.screen.WelcomeScreen
import com.example.duocita.view.screen.homeScreen
import com.example.duocita.view.screen.profileCreation.PhotoPickerScreen
import com.example.duocita.view.screen.profileCreation.ProfileAboutMeScreen
import com.example.duocita.view.screen.profileCreation.ProfileAgeScreen
import com.example.duocita.view.screen.profileCreation.ProfileCareerScreen
import com.example.duocita.view.screen.profileCreation.ProfileInterestsScreen
import com.example.duocita.view.screen.profileCreation.ProfileSedeScreen
import com.example.duocita.view.screen.splashScreen

@Composable
fun AppNavigation(){

    val profileVM: ProfileViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.ProfileTest.route){
        composable (route = AppScreens.SplashScreen.route){
            splashScreen(navController)
        }
        composable(route = AppScreens.WelcomeScreen.route){
            WelcomeScreen(navController)
        }
        //login y register
        composable(route = AppScreens.LoginScreen.route){
            com.example.duocita.view.LoginScreen(
                onLoginSuccess = {
                    navController.navigate(AppScreens.ProfileCreationName.route) {
                        // para que no vuelva a Login con el back
                        popUpTo(AppScreens.LoginScreen.route) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(AppScreens.RegisterScreen.route)
                }
            )
        }
        composable(route = AppScreens.RegisterScreen.route) {
            RegisterScreen(
                onRegistrationSuccess = { _user ->
                    navController.navigate(AppScreens.LoginScreen.route) {
                        popUpTo(AppScreens.RegisterScreen.route) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        //MAin
        composable(route = AppScreens.MainScreen.route){
            MainScreen(profileVM)
        }
        composable(route = AppScreens.ProfileCreationName.route){
            ProfileNameScreen2(navController, profileVM)
        }
        composable (route = AppScreens.ProfileCreationAge.route){
            ProfileAgeScreen(navController,profileVM)
        }
        composable(route = AppScreens.ProfileCreationSede.route){
            ProfileSedeScreen(navController,profileVM)
        }
        composable(route = AppScreens.ProfileCreationCareer.route){
            ProfileCareerScreen(navController,profileVM)
        }
        composable(route = AppScreens.ProfileCreationAboutMe.route){
            ProfileAboutMeScreen(navController, profileVM)
        }
        composable(route = AppScreens.ProfileCreationInterests.route){
            ProfileInterestsScreen(navController,profileVM)
        }
        composable (route = AppScreens.ProfileCreationPhotos.route){
            PhotoPickerScreen(navController, profileVM)
        }
        composable (route = AppScreens.HomeScreen.route){
            homeScreen(navController)
        }
        composable (route = AppScreens.ProfileScreen.route){
            ProfileScreen(profileVM)
        }
        composable(AppScreens.MatchChats.route) {
            ChatScreen(targetUserId = 1L)
        }
        //composable (AppScreens.ProfileCreationFlow.route){ ProfileCreationFlow() }



        //pruebas
        composable(AppScreens.ProfileTest.route){
            ProfileNameScreen2(navController, profileVM)
        }

    }
}