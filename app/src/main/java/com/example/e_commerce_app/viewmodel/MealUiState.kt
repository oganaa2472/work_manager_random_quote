package com.example.e_commerce_app.viewmodel

import com.example.e_commerce_app.model.Meal

data class MealUiState (
    val search : String = "",
    val meals: List<Meal> = emptyList(),
    val message:String? = null,
    val isLoading: Boolean = false
)