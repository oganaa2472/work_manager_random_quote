package com.example.e_commerce_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil3.size.Scale
import com.example.e_commerce_app.domain.model.Quote
import com.example.e_commerce_app.local.FavoritesStorages
import com.example.e_commerce_app.local.FavoritesStore
import com.example.e_commerce_app.nav.Screen
import com.example.e_commerce_app.presentation.MainViewModel
import com.example.e_commerce_app.repo.MealRepository
import com.example.e_commerce_app.retrofit.RetrofitInstance
import com.example.e_commerce_app.ui.theme.E_commerce_appTheme
import com.example.e_commerce_app.viewmodel.FavoriteScreen
import com.example.e_commerce_app.viewmodel.MealSearchScreen
import com.example.e_commerce_app.viewmodel.MealViewModel
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//
//            val storage = FavoritesStorages(this)
//            val navController = rememberNavController()
//            val repository = MealRepository(apiService = RetrofitInstance.api)
//            val viewModel : MealViewModel = viewModel{MealViewModel(repository,
//                FavoritesStore(storage)
//            )}
            E_commerce_appTheme {

                    Surface(
                        modifier = Modifier.safeContentPadding()
                    ) {

                        val viewModel = hiltViewModel<MainViewModel>()
                        MainScreen(viewModel){
                            viewModel.getQuote()
                        }
                    }
//                NavHost(
//                    navController = navController,
//                    startDestination = Screen.MealSearch.route
//                ){
//                    composable(Screen.MealSearch.route){
//                        MealSearchScreen(
//                            viewModel = viewModel,
//                            onNavigateToFav = {
//                                navController.navigate(Screen.Favorites.route)
//                            }
//                        )
//                    }
//                    composable(Screen.Favorites.route){
//                        FavoriteScreen(
//                            viewModel = viewModel,
//                            onBackClick = {
//                                navController.navigate(Screen.MealSearch.route)
//                            }
//                        )
//
//                    }
//                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel,fetchQuote:()->Unit){
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quote") },
                actions = {
                    IconButton(onClick = {
                        fetchQuote()
                    }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,contentDescription=null
                        )
                    }
                }
            )
        }
    ) {
        if(uiState.data.isEmpty()){
            Box(modifier = Modifier.padding(it).fillMaxSize()
            , contentAlignment = Alignment.Center
            ){
                Text("Nothing")
            }
        }else{
            LazyColumn(modifier = Modifier.padding(it).fillMaxSize()) {
                items(uiState.data){
                    Card(
                        modifier = Modifier.padding(8.dp).fillMaxWidth(),
                    ){
                        Column (
                            modifier=Modifier.padding(8.dp)
                        ){
                            Text(text = it.quote)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Author = ${it.author}")
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ){

                                Text(it.time.toString())
                                Text(it.workType.toString())
                            }
                        }
                    }
                }
                
            }
        }
    }
}