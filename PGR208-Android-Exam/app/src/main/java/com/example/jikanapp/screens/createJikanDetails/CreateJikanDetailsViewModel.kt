package com.example.jikanapp.screens.createJikanDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jikanapp.data.database.JikanDbRepository
import com.example.jikanapp.data.database.JikanEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CreateJikanDetailsViewModel : ViewModel() {

    private val _jikan = MutableStateFlow<JikanEntity?>(null)
    val jikan = _jikan.asStateFlow()

    fun setJikan(animeId: Int) {
        viewModelScope.launch {
            _jikan.value = JikanDbRepository.getJikanById(animeId)
        }
    }
}