package com.example.test8

import androidx.compose.runtime.Composable
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.test8.data.BookingData
import com.example.test8.screen.DetailScreen
import com.example.test8.screen.FormScreen
import com.example.test8.screen.ListScreen

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()){
    var lists = BookingData.getAllData()

    NavHost(navController = navController, startDestination = "list"){
        composable("list"){
            ListScreen(lists, navController)
        }
        composable("form"){
            FormScreen(navController)
        }
        composable("detail/{id}"){backStackEntry ->
            val argument = backStackEntry.arguments?.getString("id")
            val id = argument?.toIntOrNull() ?:0
            val data = BookingData.getDataById(id)
            DetailScreen(data = data, navController)
        }
    }
}