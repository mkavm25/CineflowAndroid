package com.cineflow.app.api;

import com.cineflow.app.models.Movie;
import com.cineflow.app.models.User;
import com.cineflow.app.models.WatchHistory;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    
    @FormUrlEncoded
    @POST("auth.php")
    Call<ApiResponse<User>> login(
            @Field("action") String action,
            @Field("email") String email,
            @Field("password") String password
    );
    
    @FormUrlEncoded
    @POST("auth.php")
    Call<ApiResponse<User>> register(
            @Field("action") String action,
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );
    
    @FormUrlEncoded
    @POST("auth.php")
    Call<ApiResponse<Void>> logout(
            @Field("action") String action
    );
    
    @GET("movies.php")
    Call<List<Movie>> getMovies();
    
    @GET("movies.php")
    Call<Movie> getMovieById(@Query("id") int id);
    
    @FormUrlEncoded
    @POST("history.php")
    Call<ApiResponse<Void>> addToHistory(
            @Field("user_id") int userId,
            @Field("movie_id") int movieId,
            @Field("progress") int progress
    );
    
    @GET("history.php")
    Call<List<WatchHistory>> getHistory(@Query("user_id") int userId);
    
    @FormUrlEncoded
    @POST("favorites.php")
    Call<ApiResponse<Boolean>> toggleFavorite(
            @Field("user_id") int userId,
            @Field("movie_id") int movieId
    );
    
    @GET("favorites.php")
    Call<List<Integer>> getFavorites(@Query("user_id") int userId);
}