import React, { useState } from 'react';
import { useQuery, useMutation } from '@apollo/client';
import { GET_SUGGESTED_MOVIES, RATE_MOVIE, ADD_TO_WATCHLIST } from './queries';
import MovieCard from './components/MovieCard';
import SearchForm from './components/SearchForm';
import './App.css';

function App() {
  const [filters, setFilters] = useState({
    genre: '',
    minRating: 0,
    maxYear: new Date().getFullYear(),
    limit: 10,
  });

  const [userId] = useState('user-123');
  const [userRatings, setUserRatings] = useState({});

  const { loading, error, data, refetch } = useQuery(GET_SUGGESTED_MOVIES, {
    variables: filters,
    pollInterval: 0,
  });

  const [rateMovie] = useMutation(RATE_MOVIE, {
    onCompleted: (data) => {
      const movieId = data.rateMovie.movieId;
      const rating = data.rateMovie.rating;
      setUserRatings((prev) => ({ ...prev, [movieId]: rating }));
    },
  });

  const [addToWatchlist] = useMutation(ADD_TO_WATCHLIST);

  const handleSearch = (newFilters) => {
    setFilters(newFilters);
    refetch(newFilters);
  };

  const handleRateMovie = (movieId, rating) => {
    rateMovie({
      variables: {
        userId,
        movieId: String(movieId),
        rating: parseFloat(rating),
      },
    });
  };

  const handleAddToWatchlist = (movieId) => {
    addToWatchlist({
      variables: {
        userId,
        movieId: String(movieId),
      },
    }).then(() => {
      alert('Added to watchlist!');
    });
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>🎬 Movie Suggestion App</h1>
        <p>Discover your next favorite movie</p>
      </header>

      <main className="App-main">
        <SearchForm onSearch={handleSearch} />

        {loading && <div className="loading">Loading movies...</div>}
        {error && <div className="error">Error: {error.message}</div>}

        {data && data.suggestedMovies && (
          <div className="movies-container">
            <h2>Suggested Movies</h2>
            <div className="movies-grid">
              {data.suggestedMovies.map((movie) => (
                <MovieCard
                  key={movie.id}
                  movie={movie}
                  rating={userRatings[movie.id]}
                  onRate={handleRateMovie}
                  onAddToWatchlist={handleAddToWatchlist}
                />
              ))}
            </div>
          </div>
        )}
      </main>
    </div>
  );
}

export default App;
