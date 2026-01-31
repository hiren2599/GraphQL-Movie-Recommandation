package com.movieapp.preferences.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "rated_movies")
public class RatedMovie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieId;

    private Double rating;

    private LocalDateTime ratedAt;

    public RatedMovie() {}

    public RatedMovie(String movieId, Double rating, LocalDateTime ratedAt) {
        this.movieId = movieId;
        this.rating = rating;
        this.ratedAt = ratedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public LocalDateTime getRatedAt() { return ratedAt; }
    public void setRatedAt(LocalDateTime ratedAt) { this.ratedAt = ratedAt; }
}

