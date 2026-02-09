package com.example.e_commerce_app.data.model

import androidx.room.PrimaryKey

data class QuoteDTO(
    val author:String,
    val id:Long,
    val quote:String,
)
