package com.example.coursestesttask.favorites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursestesttask.databinding.FragmentFavoritesBinding
import com.example.coursestesttask.home.ui.CoursesAdapter
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : Fragment() {
    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: CoursesAdapter

    private val viewModel: FavoritesViewModel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()

        viewModel.observeState().observe(viewLifecycleOwner) { state ->
            renderState(state)
        }

        viewModel.getFavorites()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupRecycler() {
        adapter = CoursesAdapter { course ->
            viewModel.onFavoriteClick(course)
        }
        with(binding) {
            favoritesRecycler.adapter = adapter
            favoritesRecycler.layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        }
    }

    private fun renderState(state: FavoritesStateUi) {
        when (state) {
            is FavoritesStateUi.Content -> {
                binding.favoritesRecycler.visibility = View.VISIBLE
                adapter.courses = ArrayList(state.courses)
                adapter.notifyDataSetChanged()
            }

            FavoritesStateUi.Empty -> {
                binding.favoritesRecycler.visibility = View.GONE
            }
        }
    }
}