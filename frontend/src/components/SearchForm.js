import React, { useState } from 'react';
import './SearchForm.css';

const GENRES = [
  'Action',
  'Drama',
  'Crime',
  'Sci-Fi',
  'Romance',
  'Comedy',
  'Thriller',
  'Horror',
  'Adventure',
];

const SearchForm = ({ onSearch }) => {
  const [formData, setFormData] = useState({
    genre: '',
    minRating: 0,
    maxYear: new Date().getFullYear(),
    limit: 10,
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: name === 'limit' || name === 'minRating' || name === 'maxYear' ? parseInt(value) : value,
    }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSearch(formData);
  };

  const handleReset = () => {
    const resetData = {
      genre: '',
      minRating: 0,
      maxYear: new Date().getFullYear(),
      limit: 10,
    };
    setFormData(resetData);
    onSearch(resetData);
  };

  return (
    <form className="search-form" onSubmit={handleSubmit}>
      <div className="form-title">
        <h2>🔍 Filter Movies</h2>
        <p>Customize your search to find the perfect movie</p>
      </div>

      <div className="form-grid">
        <div className="form-group">
          <label htmlFor="genre">Genre</label>
          <select
            id="genre"
            name="genre"
            value={formData.genre}
            onChange={handleChange}
            className="form-input"
          >
            <option value="">All Genres</option>
            {GENRES.map((genre) => (
              <option key={genre} value={genre}>
                {genre}
              </option>
            ))}
          </select>
        </div>

        <div className="form-group">
          <label htmlFor="minRating">
            Minimum Rating: {formData.minRating.toFixed(1)}
          </label>
          <input
            id="minRating"
            type="range"
            name="minRating"
            min="0"
            max="10"
            step="0.5"
            value={formData.minRating}
            onChange={handleChange}
            className="form-range"
          />
          <div className="range-labels">
            <span>0</span>
            <span>10</span>
          </div>
        </div>

        <div className="form-group">
          <label htmlFor="maxYear">Release Year (up to)</label>
          <input
            id="maxYear"
            type="number"
            name="maxYear"
            min="1900"
            max={new Date().getFullYear()}
            value={formData.maxYear}
            onChange={handleChange}
            className="form-input"
          />
        </div>

        <div className="form-group">
          <label htmlFor="limit">Number of Results</label>
          <input
            id="limit"
            type="number"
            name="limit"
            min="1"
            max="50"
            value={formData.limit}
            onChange={handleChange}
            className="form-input"
          />
        </div>
      </div>

      <div className="form-buttons">
        <button type="submit" className="btn btn-primary">
          🎬 Search Movies
        </button>
        <button type="button" className="btn btn-secondary" onClick={handleReset}>
          ↺ Reset
        </button>
      </div>
    </form>
  );
};

export default SearchForm;
