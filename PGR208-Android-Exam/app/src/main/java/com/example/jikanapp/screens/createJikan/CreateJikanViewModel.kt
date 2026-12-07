package com.example.jikanapp.screens.createJikan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jikanapp.data.database.JikanDbRepository
import com.example.jikanapp.data.database.JikanEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CreateJikanViewModel : ViewModel() {

    private val _jikans = MutableStateFlow<List<JikanEntity>>(emptyList())

    val jikans = _jikans.asStateFlow()

    fun setJikans() {
        viewModelScope.launch(Dispatchers.IO) {
            _jikans.value = JikanDbRepository.getAllJikans()
        }
    }

    init {
        setJikans()
    }

    fun insertJikan(newJikan: JikanEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val newJikanId = JikanDbRepository.insertJikan(newJikan)
            if (newJikanId != -1L) {
                val jikan = newJikan.copy(id = newJikanId.toInt())
                _jikans.value += jikan
            }
        }
    }

    fun deleteJikan(selectedJikan: JikanEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            JikanDbRepository.deleteJikan(selectedJikan)
            setJikans()
        }
    }

    fun updateJikan(selectedJikan: JikanEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            JikanDbRepository.updateJikan(selectedJikan)
            setJikans()

        }
    }
}