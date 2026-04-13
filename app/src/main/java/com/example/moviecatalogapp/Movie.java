package com.example.moviecatalogapp;
import java.io.Serializable;
import java.util.List;

public class Movie implements Serializable {
    private String title, genre, description;
    private float rating;
    private int imageResId;
    private List<Actor> actors;

    public Movie(String title, String genre, float rating, String description, int imageResId, List<Actor> actors) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
        this.description = description;
        this.imageResId = imageResId;
        this.actors = actors;
    }

    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public float getRating() { return rating; }
    public String getDescription() { return description; }
    public int getImageResId() { return imageResId; }
    public List<Actor> getActors() { return actors; }
}