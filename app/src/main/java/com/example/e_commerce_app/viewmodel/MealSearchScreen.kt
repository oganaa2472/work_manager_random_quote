package com.example.e_commerce_app.viewmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.e_commerce_app.repo.MealRepository
import com.example.e_commerce_app.retrofit.RetrofitInstance
@Composable
fun MealSearchScreen(viewModel: MealViewModel, onNavigateToFav: () -> Unit) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { /* Do something */
                onNavigateToFav()
            }) {
            Text("Go To Fav Pages")
        }
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.search,
            onValueChange = {
                it-> viewModel.searchMeals(it)
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search meals...") },
            singleLine = true
        )
        Spacer(Modifier.height(16.dp))
        when {
            uiState.isLoading ->{
                CircularProgressIndicator()
            }
            uiState.message != null->{
                Text(uiState.message.toString())
            }
            uiState.meals.isNotEmpty() ->{
                MealListScreen(viewModel,uiState.meals)
            }
        }
    }
}