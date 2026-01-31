package com.movieapp.preferences.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_preferences")
public class UserPreferences {
    @Id
    private String userId;

    private String favoriteGenres;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "user_id")
    private List<RatedMovie> ratedMovies = new ArrayList<>();

    private String watchedMovies;

    public UserPreferences() {}

    public UserPreferences(String userId, String favoriteGenres, List<RatedMovie> ratedMovies, String watchedMovies) {
        this.userId = userId;
        this.favoriteGenres = favoriteGenres;
        this.ratedMovies = ratedMovies;
        this.watchedMovies = watchedMovies;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFavoriteGenres() { return favoriteGenres; }
    public void setFavoriteGenres(String favoriteGenres) { this.favoriteGenres = favoriteGenres; }

    public List<RatedMovie> getRatedMovies() { return ratedMovies; }
    public void setRatedMovies(List<RatedMovie> ratedMovies) { this.ratedMovies = ratedMovies; }

    public String getWatchedMovies() { return watchedMovies; }
    public void setWatchedMovies(String watchedMovies) { this.watchedMovies = watchedMovies; }}