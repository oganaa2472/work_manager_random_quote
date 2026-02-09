package com.example.e_commerce_app.nav

sealed class Screen(val route:String) {
    object MealSearch : Screen("meal_search")
    object Favorites : Screen("favorites")
}
