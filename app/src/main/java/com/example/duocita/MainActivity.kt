package com.example.duocita

import androidx.navigation.NavType
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.model.User
import com.example.duocita.navigation.AppNavigation
import com.example.duocita.ui.theme.DuocitaTheme
import com.example.duocita.view.LoginScreen
import com.example.duocita.view.MatchScreen
import com.example.duocita.view.RegisterScreen
import com.example.duocita.view.profile.ProfileScreen
import com.example.duocita.view.screen.profileCreation.ProfileNameScreen2

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DuocitaTheme {
                AppNavigation()


            }
        }
    }
}

