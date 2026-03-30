package com.cineflow.app.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cineflow.app.api.ApiClient;
import com.cineflow.app.api.ApiService;
import com.cineflow.app.models.Movie;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieViewModel extends ViewModel {
    
    private MutableLiveData<List<Movie>> movies = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private MutableLiveData<String> errorMessage = new MutableLiveData<>();
    
    public LiveData<List<Movie>> getMovies() {
        return movies;
    }
    
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    
    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }
    
    public void loadMovies() {
        isLoading.setValue(true);
        
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<List<Movie>> call = apiService.getMovies();
        
        call.enqueue(new Callback<List<Movie>>() {
            @Override
            public void onResponse(Call<List<Movie>> call, Response<List<Movie>> response) {
                isLoading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    movies.setValue(response.body());
                } else {
                    errorMessage.setValue("Ошибка загрузки фильмов");
                }
            }
            
            @Override
            public void onFailure(Call<List<Movie>> call, Throwable t) {
                isLoading.setValue(false);
                errorMessage.setValue("Ошибка сети: " + t.getMessage());
            }
        });
    }
}