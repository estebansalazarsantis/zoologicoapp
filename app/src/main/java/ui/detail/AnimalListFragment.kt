package com.example.zoologicoapp.ui.list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zoologicoapp.MainActivity
import com.example.zoologicoapp.R
import com.example.zoologicoapp.databinding.FragmentAnimalListBinding
import com.example.zoologicoapp.viewmodel.AnimalViewModel
import com.example.zoologicoapp.viewmodel.AnimalViewModelFactory

class AnimalListFragment : Fragment(R.layout.fragment_animal_list) {

    private var _binding: FragmentAnimalListBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: AnimalViewModel
    private lateinit var animalAdapter: AnimalAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentAnimalListBinding.bind(view)

        val repository = (requireActivity() as MainActivity).repository
        val factory = AnimalViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[AnimalViewModel::class.java]

        setupRecyclerView()
        observeData()

        binding.progressBar.visibility = View.VISIBLE
        viewModel.loadAnimals()
    }

    private fun setupRecyclerView() {
        animalAdapter = AnimalAdapter { animal ->
            val bundle = Bundle()
            bundle.putInt("animalId", animal.id)
            findNavController().navigate(
                R.id.action_animalListFragment_to_animalDetailFragment,
                bundle
            )
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = animalAdapter
        }
    }

    private fun observeData() {
        viewModel.animals.observe(viewLifecycleOwner) { animals ->
            binding.progressBar.visibility = View.GONE
            animalAdapter.submitList(animals)
        }

        viewModel.error.observe(viewLifecycleOwner) { errorMessage ->
            binding.progressBar.visibility = View.GONE
            binding.tvError.text = errorMessage
            binding.tvError.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}