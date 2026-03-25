package com.example.zoologicoapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zoologicoapp.data.local.AnimalEntity
import com.example.zoologicoapp.data.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalViewModel(
    private val repository: AnimalRepository
) : ViewModel() {

    private val _animals = MutableLiveData<List<AnimalEntity>>()
    val animals: LiveData<List<AnimalEntity>> = _animals

    private val _animalDetail = MutableLiveData<AnimalEntity?>()
    val animalDetail: LiveData<AnimalEntity?> = _animalDetail

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadAnimals() {
        viewModelScope.launch {
            try {
                _animals.value = repository.getAnimals()
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar animales"
            }
        }
    }

    fun loadAnimalDetail(id: Int) {
        viewModelScope.launch {
            try {
                _animalDetail.value = repository.getAnimalDetail(id)
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar detalle"
            }
        }
    }
}