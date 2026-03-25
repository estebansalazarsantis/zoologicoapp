package com.example.zoologicoapp.data.remote

import com.example.zoologicoapp.data.model.Animal
import com.example.zoologicoapp.data.model.AnimalDetail
import retrofit2.http.GET
import retrofit2.http.Path

interface AnimalApi {

    @GET("animales")
    suspend fun getAnimals(): List<Animal>

    @GET("animales/{id}")
    suspend fun getAnimalById(@Path("id") id: Int): AnimalDetail
}