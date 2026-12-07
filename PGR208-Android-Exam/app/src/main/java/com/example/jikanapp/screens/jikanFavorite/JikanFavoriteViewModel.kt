package com.example.jikanapp.screens.jikanFavorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jikanapp.data.database.FavoriteJikanEntity
import com.example.jikanapp.data.database.JikanDbRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JikanFavoriteViewModel : ViewModel() {

    private val _jikans = MutableStateFlow<List<FavoriteJikanEntity>>(emptyList())
    val jikans = _jikans.asStateFlow()

    init {
        viewModelScope.launch {
            _jikans.value = JikanDbRepository.getAllFavoriteJikans()
        }
    }

    fun showAllFavorites() {
        viewModelScope.launch(Dispatchers.IO) {
            _jikans.value = JikanDbRepository.getAllFavoriteJikans()
        }
    }

    fun removeFromFavorites(selectedJikan: FavoriteJikanEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            JikanDbRepository.removeFromFavorites(selectedJikan)
            showAllFavorites()
        }
    }

    fun sortFavoritesAsc() {
        viewModelScope.launch(Dispatchers.IO) {
            val listAsc = JikanDbRepository.sortFavoritesAsc()
            _jikans.value = listAsc
        }
    }

    fun sortFavoritesByYearDesc() {
        viewModelScope.launch(Dispatchers.IO) {
            val listYearAsc = JikanDbRepository.sortFavoritesByYearDesc()
            _jikans.value = listYearAsc
        }
    }
}