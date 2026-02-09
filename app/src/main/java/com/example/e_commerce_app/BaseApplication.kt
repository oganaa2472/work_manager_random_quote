package com.example.e_commerce_app

import android.app.Application
import androidx.hilt.work.HiltWorker
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import androidx.work.WorkManager
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class BaseApplication : Application() {
    @Inject
    lateinit var hiltWorkerFactory:HiltWorkerFactory

    override fun onCreate(){
        super.onCreate()
        WorkManager.initialize(context = this, Configuration.Builder().setWorkerFactory(
            hiltWorkerFactory
        ).build())
    }
}