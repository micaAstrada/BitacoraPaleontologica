package com.example.bitpaleontologica.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bitpaleontologica.componentes.SegundaPantalla
import com.example.bitpaleontologica.componentes.Home

object Destinations {
    const val home = "home"
    const val SegundaPantalla = "SegundaPantalla"
}

@Composable
fun NavigationWrapper()
{
    val navController= rememberNavController()
    NavHost(navController = navController, startDestination = Destinations.home)
    {
        composable(Destinations.home)
        {
            Home(navigatetoHome = { navController.navigate(route = Destinations.SegundaPantalla) })
        }
        composable(Destinations.SegundaPantalla) {
            SegundaPantalla(
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(route = Destinations.home) {
                        popUpTo(Destinations.home) { inclusive = false }
                    }
                }
            )
        }
    }
}