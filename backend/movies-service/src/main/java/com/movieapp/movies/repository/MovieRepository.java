package com.movieapp.movies.repository;

import com.movieapp.movies.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByGenre(String genre);

    @Query("SELECT m FROM Movie m WHERE m.genre = ?1 AND m.rating >= ?2 AND m.releaseYear <= ?3 ORDER BY m.rating DESC")
    List<Movie> findSuggestedMovies(String genre, Double minRating, Integer maxYear);

    @Query("SELECT m FROM Movie m WHERE m.rating >= ?1 ORDER BY m.rating DESC LIMIT ?2")
    List<Movie> findTopRatedMovies(Double minRating, Integer limit);
}
