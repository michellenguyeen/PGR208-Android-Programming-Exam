package com.example.jikanapp.screens.jikanSearch

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jikanapp.data.api.Jikan
import com.example.jikanapp.data.api.JikanRepository
import com.example.jikanapp.data.database.JikanDbRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class JikanSearchViewModel : ViewModel() {
    private val _jikan = MutableStateFlow<Jikan?>(null)
    private val _jikans = MutableStateFlow<List<Jikan>>(emptyList())
    private val _idError = MutableStateFlow(false)

    private val _titleError = MutableStateFlow(false)

    val jikan = _jikan.asStateFlow()
    val jikans = _jikans.asStateFlow()
    val idError = _idError.asStateFlow()

    val titleError = _titleError.asStateFlow()


    fun setJikanById(id: Int) {
        viewModelScope.launch {
            val result = JikanRepository.getJikanById(id)
            if (result != null) {
                _jikan.value = result
                _idError.value = false
            } else {
                _jikan.value = null
                _idError.value = true
            }
        }
    }

    fun setJikansByTitle(title: String) {
        viewModelScope.launch {
            val result = JikanRepository.getJikansByTitle(title)
            if (result.isNotEmpty()) {
                _jikans.value = result
                _titleError.value = false
            } else {
                _jikans.value = emptyList()
                _titleError.value = true
            }
        }
    }

    fun addToFavorite(jikan: Jikan) {
        viewModelScope.launch(Dispatchers.IO) {
            JikanDbRepository.addFavorite(jikan)
        }
    }
}