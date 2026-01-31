package com.movieapp.movies.service;

import com.movieapp.movies.model.Movie;
import com.movieapp.movies.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> getSuggestedMovies(String genre, Double minRating, Integer maxYear, Integer limit) {
        if (minRating == null) {
            minRating = 0.0;
        }
        if (maxYear == null) {
            maxYear = 2099;
        }
        if (limit == null) {
            limit = 10;
        }

        List<Movie> movies;
        if (genre != null && !genre.isEmpty()) {
            movies = movieRepository.findSuggestedMovies(genre, minRating, maxYear);
        } else {
            movies = movieRepository.findTopRatedMovies(minRating, limit);
        }

        return movies.stream().limit(limit).toList();
    }

    public Optional<Movie> getMovieById(Long id) {
        return movieRepository.findById(id);
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }

    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public void initializeSampleData() {
        if (movieRepository.count() == 0) {
            movieRepository.saveAll(List.of(
                    new Movie(null, "The Shawshank Redemption", "Two imprisoned men bond over a number of years...", "Drama", 9.3, 1994, "https://via.placeholder.com/300x450", "Frank Darabont", "Tim Robbins, Morgan Freeman"),
                    new Movie(null, "The Dark Knight", "When the menace known as the Joker emerges...", "Action", 9.0, 2008, "https://via.placeholder.com/300x450", "Christopher Nolan", "Christian Bale, Heath Ledger"),
                    new Movie(null, "Inception", "A skilled thief who steals corporate secrets...", "Sci-Fi", 8.8, 2010, "https://via.placeholder.com/300x450", "Christopher Nolan", "Leonardo DiCaprio, Marion Cotillard"),
                    new Movie(null, "Pulp Fiction", "The lives of two mob hitmen, a boxer, a gangster...", "Crime", 8.9, 1994, "https://via.placeholder.com/300x450", "Quentin Tarantino", "John Travolta, Samuel L. Jackson"),
                    new Movie(null, "Forrest Gump", "The presidencies of Kennedy and Johnson unfold...", "Drama", 8.8, 1994, "https://via.placeholder.com/300x450", "Robert Zemeckis", "Tom Hanks, Sally Field"),
                    new Movie(null, "Interstellar", "A team of explorers travel through a wormhole...", "Sci-Fi", 8.6, 2014, "https://via.placeholder.com/300x450", "Christopher Nolan", "Matthew McConaughey, Anne Hathaway"),
                    new Movie(null, "The Matrix", "A computer hacker learns about the true nature...", "Sci-Fi", 8.7, 1999, "https://via.placeholder.com/300x450", "Lana Wachowski", "Keanu Reeves, Laurence Fishburne"),
                    new Movie(null, "Goodfellas", "The story of Henry Hill and his life in the mafia...", "Crime", 8.7, 1990, "https://via.placeholder.com/300x450", "Martin Scorsese", "Robert De Niro, Ray Liotta"),
                    new Movie(null, "The Godfather", "The aging patriarch of an organized crime dynasty...", "Crime", 9.2, 1972, "https://via.placeholder.com/300x450", "Francis Ford Coppola", "Marlon Brando, Al Pacino"),
                    new Movie(null, "Avatar", "A paraplegic Marine dispatched to the moon Pandora...", "Sci-Fi", 7.8, 2009, "https://via.placeholder.com/300x450", "James Cameron", "Sam Worthington, Zoe Saldana"),
                    new Movie(null, "The Avengers", "Earth's mightiest heroes must come together...", "Action", 8.0, 2012, "https://via.placeholder.com/300x450", "Joss Whedon", "Robert Downey Jr., Chris Evans"),
                    new Movie(null, "Titanic", "A seventeen-year-old aristocrat falls in love...", "Romance", 7.8, 1997, "https://via.placeholder.com/300x450", "James Cameron", "Leonardo DiCaprio, Kate Winslet")
            ));
        }
    }
}
