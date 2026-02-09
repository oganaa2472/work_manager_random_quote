package com.example.e_commerce_app.model

data class Meal(
    val idMeal:Int,
    val strMeal:String,
    val strMealThumb: String,
    val strInstruction:String,
    val isFavorite: Boolean = false
)
