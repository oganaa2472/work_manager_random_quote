package com.example.e_commerce_app.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name="favs")
class FavoritesStorages(context: Context) {
    private val dataStore = context.dataStore
    private  val fav_keys = stringSetPreferencesKey("fav_ids")
    val favslist : Flow<Set<String>> = dataStore.data.map {
        prefs -> prefs[fav_keys] ?: emptySet()
    }
    suspend fun addFavorites(id:String){
        dataStore.edit {
            prefs->
            val current = prefs[fav_keys]?:emptySet()
            prefs[fav_keys] = current+id
        }
    }

    suspend fun removesFavorites(id:String){
        dataStore.edit {
                prefs->
            val current = prefs[fav_keys]?:emptySet()
            prefs[fav_keys] = current-id
        }
    }
}