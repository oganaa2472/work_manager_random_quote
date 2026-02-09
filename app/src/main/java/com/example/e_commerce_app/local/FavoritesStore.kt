package com.example.e_commerce_app.local

import com.example.e_commerce_app.model.Meal
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritesStore(private val storage: FavoritesStorages, private val scope: CoroutineScope = CoroutineScope(Dispatchers.IO)) {
    private val _favorites = MutableStateFlow<List<String>>(emptyList())
    val favorites: StateFlow<List<String>> = _favorites
    init {
        scope.launch {
            storage.favslist.collect { ids ->
                _favorites.value = ids.toList()
            }
        }
    }
    fun toggleFavorite(meal: Meal) {
        scope.launch {
            if (_favorites.value.contains(meal.idMeal.toString())) {
                storage.removesFavorites(meal.idMeal.toString())
            } else {
                storage.addFavorites(meal.idMeal.toString())
            }
        }
    }
    fun isFavorite(meal: Meal): Boolean {
        return _favorites.value.contains(meal.idMeal.toString())
    }
}