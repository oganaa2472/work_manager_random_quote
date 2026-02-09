package com.example.e_commerce_app.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.e_commerce_app.local.FavoritesStore
import com.example.e_commerce_app.model.Meal
import com.example.e_commerce_app.repo.MealRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.http.Query

class MealViewModel(private val repository: MealRepository,
    private val favStore: FavoritesStore
    ) : ViewModel() {
    private val _uiState = MutableStateFlow<MealUiState>(MealUiState())

    val uiState: StateFlow<MealUiState> = _uiState.asStateFlow()
    val favorites: StateFlow<List<String>> = favStore.favorites
    fun toggleFavorite(meal: Meal) {
        favStore.toggleFavorite(meal)
    }
    fun isFavorite(meal: Meal): Boolean {
        return favStore.isFavorite(meal)
    }
    fun searchMeals(query: String){
        if(query.isBlank()) {

            _uiState.update { it.copy(
                search = "", meals = emptyList(), message = null
            ) }
            return
        }
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    search = query,
                    isLoading = true,
                    message = null
                )
            }

            try {
                val meals = repository.getMeals(query);
                _uiState.update {
                    it.copy(
                        meals = meals.meals,
                        isLoading = false,
                        message = if(meals.meals.isEmpty()) "Not found" else null
                    )
                }
            }catch (e:Exception){
                _uiState.update{
                    it.copy(
                        isLoading = false,
                        message = e.message
                    )
                }
            }
        }
    }

//    val mealsWithFavorite: Flow<List<Meal>> = combine(
//        _uiState.map { it.meals },
//        favorites
//    ) { meals, favIds ->
//        meals.map { meal ->
//            meal.copy(isFavorite = favIds.contains(meal.idMeal.toString()))
//        }
//    }
}