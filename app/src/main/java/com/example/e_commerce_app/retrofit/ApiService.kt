package com.example.e_commerce_app.retrofit

import com.example.e_commerce_app.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("search.php")
    suspend fun getMeals(
        @Query("s")
        s: String
    ): MealResponse
}
