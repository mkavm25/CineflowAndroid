package com.cineflow.app.models;

import com.google.gson.annotations.SerializedName;

public class WatchHistory {
    private int id;
    @SerializedName("user_id")
    private int userId;
    @SerializedName("movie_id")
    private int movieId;
    private int progress;
    @SerializedName("watched_at")
    private String watchedAt;
    
    private transient String title;
    private transient String poster;
    private transient String year;
    private transient String genre;
    private transient String age;
    private transient String duration;

    public WatchHistory() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }
    
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
    
    public String getWatchedAt() { return watchedAt; }
    public void setWatchedAt(String watchedAt) { this.watchedAt = watchedAt; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }
    
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}