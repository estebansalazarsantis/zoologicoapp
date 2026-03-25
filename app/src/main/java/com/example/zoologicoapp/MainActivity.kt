package com.example.zoologicoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.zoologicoapp.data.local.AppDatabase
import com.example.zoologicoapp.data.remote.RetrofitClient
import com.example.zoologicoapp.data.repository.AnimalRepository

class MainActivity : AppCompatActivity() {

    lateinit var repository: AnimalRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "zoologico_db"
        ).build()

        repository = AnimalRepository(
            api = RetrofitClient.api,
            dao = database.animalDao()
        )
    }
}