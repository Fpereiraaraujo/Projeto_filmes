package com.example.projeto_filmes.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projeto_filmes.data.api.ApiClient
import com.example.projeto_filmes.data.api.MovieApiService
import com.example.projeto_filmes.data.repository.MovieRepository
import com.example.projeto_filmes.data.viewmodel.MovieListViewModelFactory
import com.example.projeto_filmes.databinding.FragmentMovieListBinding

class MovieListFragment : Fragment() {

    private lateinit var binding: FragmentMovieListBinding
    private lateinit var viewModel: MovieListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMovieListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configura API e Repository
        val api = ApiClient.retrofit.create(MovieApiService::class.java)
        val repository = MovieRepository(api)

        // Factory corrigida para aceitar Repository
        val factory = MovieListViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[MovieListViewModel::class.java]

        // Configura RecyclerView
        val adapter = MovieAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        // Observa lista de filmes
        viewModel.movies.observe(viewLifecycleOwner) { movies ->
            adapter.submitList(movies)
        }

        // Carrega filmes da API
        viewModel.fetchMovies()
    }
}
