import gql from 'graphql-tag';

export const GET_SUGGESTED_MOVIES = gql`
  query GetSuggestedMovies(
    $genre: String
    $minRating: Float
    $maxYear: Int
    $limit: Int
  ) {
    suggestedMovies(
      genre: $genre
      minRating: $minRating
      maxYear: $maxYear
      limit: $limit
    ) {
      id
      title
      description
      genre
      rating
      releaseYear
      posterUrl
      director
      cast
    }
  }
`;

export const GET_USER_PREFERENCES = gql`
  query GetUserPreferences($userId: ID!) {
    userPreferences(userId: $userId) {
      userId
      favoriteGenres
      ratedMovies {
        movieId
        rating
        ratedAt
      }
      watchedMovies
    }
  }
`;

export const RATE_MOVIE = gql`
  mutation RateMovie($userId: ID!, $movieId: ID!, $rating: Float!) {
    rateMovie(userId: $userId, movieId: $movieId, rating: $rating) {
      movieId
      rating
      ratedAt
    }
  }
`;

export const ADD_TO_WATCHLIST = gql`
  mutation AddToWatchlist($userId: ID!, $movieId: ID!) {
    addToWatchlist(userId: $userId, movieId: $movieId) {
      userId
      watchedMovies
    }
  }
`;
