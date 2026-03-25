package com.example.zoologicoapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AnimalDao {

    @Query("SELECT * FROM animals")
    suspend fun getAllAnimals(): List<AnimalEntity>

    @Query("SELECT * FROM animals WHERE id = :id")
    suspend fun getAnimalById(id: Int): AnimalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimals(animals: List<AnimalEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimal(animal: AnimalEntity)
}