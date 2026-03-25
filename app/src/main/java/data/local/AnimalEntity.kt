package com.example.zoologicoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class AnimalEntity(
    @PrimaryKey
    val id: Int,
    val nombre: String,
    val especie: String,
    val habitat: String,
    val dieta: String,
    val imagen: String,
    val descripcion: String = "",
    val estadoDeConservacion: String = "",
    val esperanzaDeVida: String = "",
    val pesoPromedio: String = "",
    val alturaPromedio: String = "",
    val datosCuriosos: List<String> = emptyList(),
    val comidasFavoritas: List<String> = emptyList(),
    val predadoresNaturales: List<String> = emptyList()
)