package com.example.e_commerce_app.repo

import com.example.e_commerce_app.model.MealResponse
import com.example.e_commerce_app.retrofit.ApiService

class MealRepository(private val apiService: ApiService) {
    suspend fun getMeals(query: String): MealResponse {
        // 3. Pass the query variable to the API
        return apiService.getMeals(query)
    }
}