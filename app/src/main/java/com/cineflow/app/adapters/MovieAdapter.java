package com.cineflow.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cineflow.app.R;
import com.cineflow.app.models.Movie;
import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
    
    private List<Movie> movies = new ArrayList<>();
    private OnMovieClickListener listener;
    
    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
    }
    
    public MovieAdapter(OnMovieClickListener listener) {
        this.listener = listener;
    }
    
    public void setMovies(List<Movie> movies) {
        this.movies = movies;
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
        holder.itemView.setOnClickListener(v -> listener.onMovieClick(movie));
    }
    
    @Override
    public int getItemCount() {
        return movies.size();
    }
    
    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvRating;
        TextView tvTitle;
        TextView tvMeta;
        TextView tvDesc;
        
        MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivPoster);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvMeta = itemView.findViewById(R.id.tvMeta);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
        
        void bind(Movie movie) {
            Glide.with(itemView.getContext())
                    .load("http://192.168.1.100/cineflow/" + movie.getPoster())
                    .placeholder(R.drawable.placeholder)
                    .into(ivPoster);
            
            tvRating.setText(String.valueOf(movie.getRating()));
            tvTitle.setText(movie.getTitle());
            tvMeta.setText(movie.getYear() + ", " + movie.getDuration());
            tvDesc.setText(movie.getDescription());
        }
    }
}