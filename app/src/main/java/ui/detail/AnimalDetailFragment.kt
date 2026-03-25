package com.example.zoologicoapp.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.zoologicoapp.MainActivity
import com.example.zoologicoapp.R
import com.example.zoologicoapp.databinding.FragmentAnimalDetailBinding
import com.example.zoologicoapp.viewmodel.AnimalViewModel
import com.example.zoologicoapp.viewmodel.AnimalViewModelFactory

class AnimalDetailFragment : Fragment(R.layout.fragment_animal_detail) {

    private var _binding: FragmentAnimalDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: AnimalViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentAnimalDetailBinding.bind(view)

        val repository = (requireActivity() as MainActivity).repository
        val factory = AnimalViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AnimalViewModel::class.java]

        val animalId = arguments?.getInt("animalId") ?: 0

        observeData()

        binding.progressBarDetail.visibility = View.VISIBLE
        viewModel.loadAnimalDetail(animalId)

        binding.btnEmail.setOnClickListener {
            sendEmail()
        }
    }

    private fun observeData() {
        viewModel.animalDetail.observe(viewLifecycleOwner) { animal ->
            binding.progressBarDetail.visibility = View.GONE

            if (animal != null) {
                binding.ivAnimalDetail.load(animal.imagen)
                binding.tvNombreDetail.text = animal.nombre
                binding.tvEspecieDetail.text = animal.especie
                binding.tvHabitatDetail.text = animal.habitat
                binding.tvDietaDetail.text = animal.dieta
                binding.tvDescripcionDetail.text = animal.descripcion
                binding.tvConservacionDetail.text = animal.estadoDeConservacion
                binding.tvVidaDetail.text = animal.esperanzaDeVida
                binding.tvPesoDetail.text = animal.pesoPromedio
                binding.tvAlturaDetail.text = animal.alturaPromedio
                binding.tvDatosCuriososDetail.text = animal.datosCuriosos.joinToString(", ")
                binding.tvComidasDetail.text = animal.comidasFavoritas.joinToString(", ")
                binding.tvPredadoresDetail.text = animal.predadoresNaturales.joinToString(", ")
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { errorMessage ->
            binding.progressBarDetail.visibility = View.GONE
            binding.tvErrorDetail.text = errorMessage
            binding.tvErrorDetail.visibility = View.VISIBLE
        }
    }

    private fun sendEmail() {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_subject))
            putExtra(Intent.EXTRA_TEXT, getString(R.string.email_body))
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}