package com.example.e_commerce_app.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.e_commerce_app.domain.model.Quote
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(quote: Quote)
    @Query("Select * from Quote order by time desc")
    fun getAllQuotes(): Flow<List<Quote>>
}