package com.example.duocita.view.screen

import android.annotation.SuppressLint

import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.duocita.controller.profile.ProfileViewModel
import com.example.duocita.navigation.AppScreens
import com.example.duocita.view.ChatScreen
import com.example.duocita.view.profile.ProfileScreen


@Composable
fun MainScreen(vm: ProfileViewModel){
    val navController = rememberNavController()

    Scaffold (
        bottomBar = {BottomNavigationBar(navController)}
    ){
        innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppScreens.HomeScreen.route,
            modifier = Modifier.padding(innerPadding)
        ){
            composable (AppScreens.HomeScreen.route){homeScreen(navController)}
            composable (AppScreens.ProfileScreen.route){ ProfileScreen(vm) }//falta la vista
            composable(AppScreens.MatchChats.route) {
                ChatScreen(targetUserId = 1L)
            }//falta la vista
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar {
        // PERFIL
        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == AppScreens.ProfileScreen.route } == true,
            onClick = {
                navController.navigate(AppScreens.ProfileScreen.route) {
                    launchSingleTop = true
                    restoreState = true
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                }
            },
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )

        // HOME
        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == AppScreens.HomeScreen.route } == true,
            onClick = {
                navController.navigate(AppScreens.HomeScreen.route) {
                    launchSingleTop = true
                    restoreState = true
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                }
            },
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )

        // MATCHES
        NavigationBarItem(
            selected = currentDestination?.hierarchy?.any { it.route == AppScreens.MatchChats.route } == true,
            onClick = {
                navController.navigate(AppScreens.MatchChats.route) {
                    launchSingleTop = true
                    restoreState = true
                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                }
            },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Match") },
            label = { Text("Match") }
        )
    }
}


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun homeScreen(navController: NavHostController) {

    homeBodyScreen()
}

@Composable
fun homeBodyScreen(modifier: Modifier = Modifier){

    HomeRandomProfile()
}


