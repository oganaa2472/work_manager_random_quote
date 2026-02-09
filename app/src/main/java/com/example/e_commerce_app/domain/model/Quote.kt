package com.example.e_commerce_app.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Quote(
    val author:String,
    @PrimaryKey
    val id:Long,
    val quote:String,
    val workType: String = "",
    val time:Long = System.currentTimeMillis()
)
