package com.example.e_commerce_app.domain.use_case

import com.example.e_commerce_app.data.repo.QuoteRepoImpl
import javax.inject.Inject

class SetupPeriodicWorkRequestUseCase @Inject constructor(private val quiteRepo: QuoteRepoImpl) {
    operator fun invoke() =quiteRepo.setPeriodicWorkRequest()
}