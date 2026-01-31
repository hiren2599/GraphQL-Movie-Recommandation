package com.movieapp.movies.graphql;

import com.movieapp.movies.model.Movie;
import com.movieapp.movies.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class MovieResolver {

    @Autowired
    private MovieService movieService;

    @QueryMapping
    public List<Movie> suggestedMovies(
            @Argument String genre,
            @Argument Double minRating,
            @Argument Integer maxYear,
            @Argument Integer limit) {
        return movieService.getSuggestedMovies(genre, minRating, maxYear, limit);
    }

    @QueryMapping
    public Optional<Movie> movie(@Argument String id) {
        try {
            return movieService.getMovieById(Long.parseLong(id));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}
