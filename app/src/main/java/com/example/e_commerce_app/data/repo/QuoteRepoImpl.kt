package com.example.e_commerce_app.data.repo

import androidx.compose.ui.unit.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.e_commerce_app.data.local.QuoteDAO
import com.example.e_commerce_app.data.worker.FetchWorker
import com.example.e_commerce_app.data.worker.PeriodicWorker
import com.example.e_commerce_app.domain.model.Quote
import com.example.e_commerce_app.domain.repo.QuoteRepository
import kotlinx.coroutines.flow.Flow
import java.util.concurrent.TimeUnit

class QuoteRepoImpl(private val workManager: WorkManager,private val quoteDAO: QuoteDAO): QuoteRepository {
    override fun getQuote(): Flow<Quote> {
        val constraints = androidx.work.Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED).build()
        val workRequest = OneTimeWorkRequestBuilder<FetchWorker>().setConstraints(constraints)
            .build()
        workManager.enqueue(workRequest)
        TODO("Not yet implemented")
    }

    override fun getAllQuotes(): Flow<List<Quote>> = quoteDAO.getAllQuotes()


    override fun setPeriodicWorkRequest() {
        val constraints = androidx.work.Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED).build()
        val workRequest = PeriodicWorkRequest.Builder(PeriodicWorker::class.java,
            15, TimeUnit.MINUTES

        ).setConstraints(constraints)
            .build()

        workManager.enqueueUniquePeriodicWork("anyname",
            ExistingPeriodicWorkPolicy.UPDATE,workRequest
            )
    }
}