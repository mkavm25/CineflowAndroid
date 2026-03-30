package com.cineflow.app.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cineflow.app.R;
import com.cineflow.app.adapters.MovieAdapter;
import com.cineflow.app.databinding.FragmentHomeBinding;
import com.cineflow.app.viewmodels.MovieViewModel;

public class HomeFragment extends Fragment {
    
    private FragmentHomeBinding binding;
    private MovieViewModel movieViewModel;
    private MovieAdapter movieAdapter;
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        
        movieViewModel = new ViewModelProvider(this).get(MovieViewModel.class);
        
        setupRecyclerView();
        observeMovies();
        movieViewModel.loadMovies();
        
        return binding.getRoot();
    }
    
    private void setupRecyclerView() {
        movieAdapter = new MovieAdapter(movie -> {
            // TODO: открыть детальную страницу
        });
        
        binding.recyclerViewMovies.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.recyclerViewMovies.setAdapter(movieAdapter);
    }
    
    private void observeMovies() {
        movieViewModel.getMovies().observe(getViewLifecycleOwner(), movies -> {
            if (movies != null && !movies.isEmpty()) {
                movieAdapter.setMovies(movies);
            }
        });
        
        movieViewModel.getIsLoading().observe(getViewLifecycleOwner(), isLoading -> {
            // показать/скрыть прогресс
        });
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}