package com.movieapp.preferences.graphql;

import com.movieapp.preferences.model.RatedMovie;
import com.movieapp.preferences.model.UserPreferences;
import com.movieapp.preferences.service.PreferencesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class PreferencesResolver {

    @Autowired
    private PreferencesService preferencesService;

    @QueryMapping
    public UserPreferences userPreferences(@Argument String userId) {
        return preferencesService.getUserPreferences(userId);
    }

    @MutationMapping
    public RatedMovie rateMovie(
            @Argument String userId,
            @Argument String movieId,
            @Argument Double rating) {
        return preferencesService.rateMovie(userId, movieId, rating);
    }

    @MutationMapping
    public UserPreferences addToWatchlist(
            @Argument String userId,
            @Argument String movieId) {
        return preferencesService.addToWatchlist(userId, movieId);
    }
}
