package com.example.zoologicoapp.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.zoologicoapp.data.local.AnimalEntity
import com.example.zoologicoapp.databinding.ItemAnimalBinding

class AnimalAdapter(
    private val onClick: (AnimalEntity) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    private val animalList = mutableListOf<AnimalEntity>()

    fun submitList(newList: List<AnimalEntity>) {
        animalList.clear()
        animalList.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val binding = ItemAnimalBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AnimalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        holder.bind(animalList[position])
    }

    override fun getItemCount(): Int = animalList.size

    inner class AnimalViewHolder(
        private val binding: ItemAnimalBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(animal: AnimalEntity) {
            binding.tvNombre.text = animal.nombre
            binding.tvEspecie.text = animal.especie
            binding.tvHabitat.text = animal.habitat
            binding.ivAnimal.load(animal.imagen)

            binding.root.setOnClickListener {
                onClick(animal)
            }
        }
    }
}