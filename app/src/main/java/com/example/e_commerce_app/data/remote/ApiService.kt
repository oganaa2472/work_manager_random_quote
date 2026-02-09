package com.example.e_commerce_app.data.remote

import com.example.e_commerce_app.data.model.QuoteDTO
import retrofit2.http.GET

interface ApiServices {
    // https://dummyjson.com/quotes/random
    @GET("quotes/random")
    suspend fun getQuotes(): QuoteDTO
}