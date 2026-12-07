package com.example.jikanapp.screens.jikanShowAll

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jikanapp.data.api.Jikan
import com.example.jikanapp.data.api.JikanRepository
import com.example.jikanapp.data.database.JikanDbRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class JikanShowAllViewModel : ViewModel() {

    private val _jikans = MutableStateFlow<List<Jikan>>(emptyList())
    val jikans = _jikans.asStateFlow()

    init {
        viewModelScope.launch {
            _jikans.value = JikanRepository.getAllJikan()
        }
    }

    fun addToFavorite(jikan: Jikan) {
        viewModelScope.launch(Dispatchers.IO) {
            JikanDbRepository.addFavorite(jikan)
        }
    }

}
