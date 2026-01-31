import React from 'react';
import './MovieCard.css';

const MovieCard = ({ movie, rating, onRate, onAddToWatchlist }) => {
  return (
    <div className="movie-card">
      <div className="movie-poster">
        <img src={movie.posterUrl} alt={movie.title} />
        <div className="movie-rating">
          <span className="rating-badge">⭐ {movie.rating.toFixed(1)}</span>
        </div>
      </div>
      <div className="movie-info">
        <h3>{movie.title}</h3>
        <p className="movie-meta">
          <span>{movie.genre}</span> • <span>{movie.releaseYear}</span>
        </p>
        <p className="movie-director">
          <strong>Director:</strong> {movie.director}
        </p>
        <p className="movie-description">{movie.description}</p>
        <p className="movie-cast">
          <strong>Cast:</strong> {movie.cast.join(', ')}
        </p>

        <div className="movie-actions">
          <div className="rating-input">
            <label htmlFor={`rating-${movie.id}`}>Rate: </label>
            <select
              id={`rating-${movie.id}`}
              defaultValue={rating || ''}
              onChange={(e) => onRate(movie.id, e.target.value)}
              className="rating-select"
            >
              <option value="">Select rating</option>
              <option value="1">1 - Poor</option>
              <option value="2">2 - Fair</option>
              <option value="3">3 - Good</option>
              <option value="4">4 - Very Good</option>
              <option value="5">5 - Excellent</option>
            </select>
          </div>
          <button
            className="btn btn-watchlist"
            onClick={() => onAddToWatchlist(movie.id)}
          >
            📌 Add to Watchlist
          </button>
        </div>
      </div>
    </div>
  );
};

export default MovieCard;
