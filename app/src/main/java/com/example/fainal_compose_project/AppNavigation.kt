package com.example.fainal_compose_project

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
// NavType → يحدد نوع البيانات اللي بتتنقل بين الشاشات (String, Int, Boolean...)
import androidx.navigation.NavType
// NavHost → الحاوية الرئيسية اللي بتشمل كل الشاشات وتتحكم بالتنقل بينهم
import androidx.navigation.compose.NavHost
// composable → دالة تسجّل كل شاشة في نظام الـ Navigation
import androidx.navigation.compose.composable
// rememberNavController → ينشئ ويحفظ الـ NavController طول عمر الـ Composable
import androidx.navigation.compose.rememberNavController
// navArgument → يحدد البيانات اللي بتستقبلها الشاشة من الشاشة السابقة
import androidx.navigation.navArgument
// URLDecoder → يحوّل النص المشفّر (مثل %20) لنص عادي عند الاستقبال
import java.net.URLDecoder
// URLEncoder → يشفّر النص عشان يكون آمن للإرسال في الـ URL (مثل المسافات والرموز)
import java.net.URLEncoder



sealed class Screen(val route: String) {

    object Splash     : Screen("splash")
    object Login      : Screen("login")
    object Home       : Screen("home")
    object Categories : Screen("categories")
    object Cart       : Screen("cart")
    object Favorite   : Screen("favorite")
    object Account    : Screen("account")
    object Orders     : Screen("orders")


    object CategoryList : Screen("category_list/{categoryName}") {


        fun createRoute(categoryName: String): String {
            return "category_list/${URLEncoder.encode(categoryName, "UTF-8")}"
        }
    }



    object ProductDetails : Screen("product_details/{imageRes}/{name}") {

        fun createRoute(imageRes: Int, name: String): String {
            return "product_details/$imageRes/${URLEncoder.encode(name, "UTF-8")}"
        }
    }
}



@Composable
fun AppNavigation() {


    val navController = rememberNavController()


    val viewModel: ProductModel = viewModel()


    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route
    ) {


        composable(Screen.Splash.route) {
            SplashScreen(onSplashFinished = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Login.route) {
            LoginScreen(onLoginClick = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            })
        }


        composable(Screen.Home.route) {
            HomeScreen(navController, viewModel)
        }

        composable(Screen.Categories.route) {
            CategoriesScreen(navController, viewModel)
        }

        composable(
            route     = Screen.CategoryList.route,
            arguments = listOf(
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val categoryName = backStackEntry.arguments
                ?.getString("categoryName")
                ?.let { URLDecoder.decode(it, "UTF-8") }
                ?: ""

            CategoryListScreen(navController, viewModel, categoryName)
        }


        composable(
            route     = Screen.ProductDetails.route,
            arguments = listOf(
                navArgument("imageRes") { type = NavType.IntType },
                navArgument("name")     { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val imageRes = backStackEntry.arguments?.getInt("imageRes") ?: 0

            val name = backStackEntry.arguments
                ?.getString("name")
                ?.let { URLDecoder.decode(it, "UTF-8") }
                ?: ""

            ProductDetailsScreen(navController, viewModel, imageRes, name)
        }


        composable(Screen.Cart.route)     { CartScreen(navController, viewModel) }
        composable(Screen.Favorite.route) { FavoriteScreen(navController, viewModel) }
        composable(Screen.Account.route)  { AccountScreen(navController, viewModel) }
        composable(Screen.Orders.route)   { OrdersScreen(navController, viewModel) }
    }
}