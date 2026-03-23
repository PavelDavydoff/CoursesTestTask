package com.example.coursestesttask.home.ui

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursestesttask.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModel()

    private lateinit var coursesAdapter: CoursesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeState()

        binding.sortButton.setOnClickListener {
            viewModel.sortByDate()
        }
    }

    private fun setupRecyclerView() {
        coursesAdapter = CoursesAdapter { course ->
            viewModel.onFavoriteClick(course)
        }
        with(binding) {
            recyclerView.adapter = coursesAdapter
            recyclerView.layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        }
    }

    private fun observeState() {
        lifecycleScope.launch {
            viewModel.state.collect { uiState ->

                binding.progressBar.visibility =
                    if (uiState.isLoading) View.VISIBLE else View.GONE

                uiState.error?.let {
                    Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                }

                coursesAdapter.courses.clear()
                coursesAdapter.courses.addAll(uiState.courses)
                coursesAdapter.notifyDataSetChanged()

                Log.d("Список курсов", uiState.courses.toString())
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}