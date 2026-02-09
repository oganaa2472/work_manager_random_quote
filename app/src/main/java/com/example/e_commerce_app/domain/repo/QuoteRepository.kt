package com.example.e_commerce_app.domain.repo

import com.example.e_commerce_app.domain.model.Quote
import kotlinx.coroutines.flow.Flow

interface QuoteRepository {

    fun getQuote(): Flow<Quote>

    fun getAllQuotes(): Flow<List<Quote>>

    fun setPeriodicWorkRequest()

}