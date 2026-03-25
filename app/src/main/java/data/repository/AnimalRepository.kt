package com.example.zoologicoapp.data.repository

import com.example.zoologicoapp.data.local.AnimalDao
import com.example.zoologicoapp.data.local.AnimalEntity
import com.example.zoologicoapp.data.model.Animal
import com.example.zoologicoapp.data.model.AnimalDetail
import com.example.zoologicoapp.data.remote.AnimalApi

class AnimalRepository(
    private val api: AnimalApi,
    private val dao: AnimalDao
) {

    suspend fun getAnimals(): List<AnimalEntity> {
        return try {
            val remoteAnimals = api.getAnimals()
            val entities = remoteAnimals.map { animal ->
                animal.toEntityPreservingDetail()
            }
            dao.insertAnimals(entities)
            dao.getAllAnimals()
        } catch (e: Exception) {
            dao.getAllAnimals()
        }
    }

    suspend fun getAnimalDetail(id: Int): AnimalEntity? {
        return try {
            val remoteAnimal = api.getAnimalById(id)
            val entity = remoteAnimal.toEntity()
            dao.insertAnimal(entity)
            dao.getAnimalById(id)
        } catch (e: Exception) {
            dao.getAnimalById(id)
        }
    }

    private suspend fun Animal.toEntityPreservingDetail(): AnimalEntity {
        val localAnimal = dao.getAnimalById(id)

        return AnimalEntity(
            id = id,
            nombre = nombre,
            especie = especie,
            habitat = habitat,
            dieta = dieta,
            imagen = imagen,
            descripcion = localAnimal?.descripcion ?: "",
            estadoDeConservacion = localAnimal?.estadoDeConservacion ?: "",
            esperanzaDeVida = localAnimal?.esperanzaDeVida ?: "",
            pesoPromedio = localAnimal?.pesoPromedio ?: "",
            alturaPromedio = localAnimal?.alturaPromedio ?: "",
            datosCuriosos = localAnimal?.datosCuriosos ?: emptyList(),
            comidasFavoritas = localAnimal?.comidasFavoritas ?: emptyList(),
            predadoresNaturales = localAnimal?.predadoresNaturales ?: emptyList()
        )
    }

    private fun AnimalDetail.toEntity(): AnimalEntity {
        return AnimalEntity(
            id = id,
            nombre = nombre,
            especie = especie,
            habitat = habitat,
            dieta = dieta,
            imagen = imagen,
            descripcion = descripcion,
            estadoDeConservacion = estadoDeConservacion,
            esperanzaDeVida = esperanzaDeVida,
            pesoPromedio = pesoPromedio,
            alturaPromedio = alturaPromedio,
            datosCuriosos = datosCuriosos,
            comidasFavoritas = comidasFavoritas,
            predadoresNaturales = predadoresNaturales
        )
    }
}