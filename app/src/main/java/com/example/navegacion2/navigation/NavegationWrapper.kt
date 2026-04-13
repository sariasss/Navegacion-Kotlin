package com.example.navegacion2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun NavigationWrapper(modifier: Modifier= Modifier){
    val navController = rememberNavController();

    NavHost(
        navController = navController,
        startDestination = AppDestinations.Screen01.route,
        modifier = modifier
    ){
        composable (route= AppDestinations.Screen01.route ){
            Screen01(onNavigateToScreen02 = {
                navController.navigate(AppDestinations.Screen02.route)
            })
        }
        composable(route = AppDestinations.Screen02.route){
            Screen02 { value->
                navController.navigate(route = AppDestinations.Screen03.createRoute(value))
            }
        }
        composable (
            route= AppDestinations.Screen03.route,
            arguments = listOf(
                navArgument("param"){
                    type= NavType.StringType
                    nullable=false
                }
            )
        ){
            backStackEntry ->
            val param = backStackEntry.arguments?.getString("param").orEmpty()
            Screen03(param)
        }
    }
}