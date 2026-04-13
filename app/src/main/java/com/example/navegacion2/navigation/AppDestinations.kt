package com.example.navegacion2.navigation

import android.net.Uri

sealed class AppDestinations(val route: String){
    data object Screen01 : AppDestinations("screen01")
    data object Screen02 : AppDestinations("screen02")
    data object Screen03 : AppDestinations("screen03/{param}"){
        fun createRoute(param: String): String = "screen03/${Uri.encode(param)}"
    }
}