package com.example.pagination_practice4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pagination_practice4.ui.theme.Pagination_Practice4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pagination_Practice4Theme {
                NavComponent()
            }
        }
    }
}

@Composable
fun NavComponent(){

    val navController = rememberNavController() // to define the state of the navigation

    NavHost(navController = navController, startDestination = "Screen1")
    {
        composable("Screen1") {
            UsersUI(navController = navController)
        }

        composable("Screen2/{characterName}/{gender}/{location}/{origin}") {  backStackEntry ->
            val characterName = backStackEntry.arguments?.getString("characterName") ?: ""
            val characterGender = backStackEntry.arguments?.getString("gender") ?: ""
            val characterLocation = backStackEntry.arguments?.getString("location") ?: ""
            val characterOrigin = backStackEntry.arguments?.getString("origin") ?: ""
            ProfileUI(navController = navController, characterName = characterName, characterGender = characterGender,
                characterLocation = characterLocation, characterOrigin = characterOrigin)
        }
    }
}
