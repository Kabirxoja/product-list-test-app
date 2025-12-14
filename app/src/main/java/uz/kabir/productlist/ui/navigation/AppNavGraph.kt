package uz.kabir.productlist.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import uz.kabir.productlist.ui.screens.DetailScreen
import uz.kabir.productlist.ui.screens.MainScreen

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = NavRoute.Main.route,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(NavRoute.Main.route){
            MainScreen(navController = navController)
        }

        composable(NavRoute.Details.route) {
            DetailScreen(navController = navController)
        }
    }
}