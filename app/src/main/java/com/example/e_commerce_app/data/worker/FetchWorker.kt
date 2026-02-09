package com.example.e_commerce_app.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.e_commerce_app.data.local.QuoteDAO
import com.example.e_commerce_app.data.mapper.toDomain
import com.example.e_commerce_app.data.remote.ApiServices
import dagger.assisted.AssistedInject

const val One_time_work_request = "ONE_TIME_WORK_REQUEST"

@HiltWorker
class FetchWorker @AssistedInject constructor(
    private val context: Context,
    private val workerPara: WorkerParameters,
    private val apiServices: ApiServices,
    private val quoteDao: QuoteDAO
    ) : CoroutineWorker(context,workerPara){
    override suspend fun doWork(): Result {

        return try{
            val response = apiServices.getQuotes().toDomain(One_time_work_request)
            quoteDao.insert(response)
            Result.success()
        }catch (
            e: Exception
        ){
            Result.failure()
        }

    }

}