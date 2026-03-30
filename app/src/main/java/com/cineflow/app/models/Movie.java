package com.cineflow.app.models;

import com.google.gson.annotations.SerializedName;

public class Movie {
    private int id;
    private String title;
    private int year;
    private String genre;
    private String country;
    @SerializedName("age_rating")
    private String ageRating;
    private double rating;
    private String description;
    private String director;
    private String cast;
    private String duration;
    private String poster;
    @SerializedName("background_image")
    private String backgroundImage;
    @SerializedName("is_series")
    private int isSeries;

    public Movie() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getAgeRating() { return ageRating; }
    public void setAgeRating(String ageRating) { this.ageRating = ageRating; }
    
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    
    public String getCast() { return cast; }
    public void setCast(String cast) { this.cast = cast; }
    
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    
    public String getPoster() { return poster; }
    public void setPoster(String poster) { this.poster = poster; }
    
    public String getBackgroundImage() { return backgroundImage; }
    public void setBackgroundImage(String backgroundImage) { this.backgroundImage = backgroundImage; }
    
    public int getIsSeries() { return isSeries; }
    public void setIsSeries(int isSeries) { this.isSeries = isSeries; }
}