package uz.kabir.productlist.ui.navigation

sealed class NavRoute(val route: String) {
    object Main : NavRoute("main")
    object Details : NavRoute("details")
}