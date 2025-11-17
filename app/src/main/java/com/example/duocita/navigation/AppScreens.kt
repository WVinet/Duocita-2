package com.example.duocita.navigation

sealed class AppScreens (val route: String){
    //Splash
    object SplashScreen : AppScreens("splash_screen")
    //welcome
    object  WelcomeScreen: AppScreens("welcome_screen")
    //login/registrate
    object  LoginScreen: AppScreens("login_screen")
    object RegisterScreen: AppScreens("register_screen")
    //MainScreen
    object MainScreen: AppScreens("main_screen")
    //Profile Creation
    object  ProfileCreationName: AppScreens("profile_creation/name")
    object ProfileCreationAge: AppScreens ("profile_creation/age")
    object ProfileCreationSede: AppScreens ("profile_creation/sede")
    object ProfileCreationCareer: AppScreens ("profile_creation/career")
    object ProfileCreationAboutMe: AppScreens ("profile_creation/about_me")
    object ProfileCreationInterests: AppScreens ("profile_creation/interests")
    object ProfileCreationPhotos: AppScreens ("profile_creation/photos")
    //Home
    object HomeScreen : AppScreens ("home")
    //Profile
    object ProfileScreen : AppScreens ("profile")
    object ProfileCreationFlow : AppScreens ("profile_flow")
    //Chat/Matchs
    object MatchChats : AppScreens ("chat_match")



    //para prueba
    object ProfileTest : AppScreens("profile_test")


}