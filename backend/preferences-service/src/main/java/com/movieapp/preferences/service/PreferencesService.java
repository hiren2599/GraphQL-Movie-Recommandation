package com.movieapp.preferences.service;

import com.movieapp.preferences.model.RatedMovie;
import com.movieapp.preferences.model.UserPreferences;
import com.movieapp.preferences.repository.UserPreferencesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PreferencesService {

    @Autowired
    private UserPreferencesRepository preferencesRepository;

    public UserPreferences getUserPreferences(String userId) {
        return preferencesRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultPreferences(userId));
    }

    public RatedMovie rateMovie(String userId, String movieId, Double rating) {
        UserPreferences prefs = getUserPreferences(userId);
        RatedMovie ratedMovie = new RatedMovie(movieId, rating, LocalDateTime.now());
        
        // Remove if already rated
        prefs.getRatedMovies().removeIf(r -> r.getMovieId().equals(movieId));
        prefs.getRatedMovies().add(ratedMovie);
        
        preferencesRepository.save(prefs);
        return ratedMovie;
    }

    public UserPreferences addToWatchlist(String userId, String movieId) {
        UserPreferences prefs = getUserPreferences(userId);
        String watched = prefs.getWatchedMovies() != null ? prefs.getWatchedMovies() : "";
        if (!watched.contains(movieId)) {
            watched = watched.isEmpty() ? movieId : watched + "," + movieId;
            prefs.setWatchedMovies(watched);
        }
        return preferencesRepository.save(prefs);
    }

    public UserPreferences setFavoriteGenres(String userId, java.util.List<String> genres) {
        UserPreferences prefs = getUserPreferences(userId);
        prefs.setFavoriteGenres(String.join(",", genres));        return preferencesRepository.save(prefs);
    }

    private UserPreferences createDefaultPreferences(String userId) {
        UserPreferences prefs = new UserPreferences();
        prefs.setUserId(userId);
        return preferencesRepository.save(prefs);
    }
}