package com.example.e_commerce_app.data.di

import android.content.Context
import androidx.work.WorkManager
import com.example.e_commerce_app.data.local.QuoteDAO
import com.example.e_commerce_app.data.local.QuoteDatabase
import com.example.e_commerce_app.data.remote.ApiServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//
@InstallIn(SingletonComponent::class)
@Module
class DataModule {
    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit{
        return Retrofit.Builder().baseUrl("https://dummyjson.com")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }
    @Provides
    fun provideApiService(retrofit: Retrofit): ApiServices{
        return retrofit.create(ApiServices::class.java)
    }

    @Provides
    fun provideDatabase(@ApplicationContext context: Context): QuoteDatabase{
        return QuoteDatabase.getInstance(context)
    }
    @Provides
    fun provideDao(db:QuoteDatabase): QuoteDAO{
        return db.getQuoteDao()
    }

    @Provides
    @Singleton
    fun provideWorkManager(@ApplicationContext context: Context): WorkManager{
        return WorkManager.getInstance(context)
    }
}