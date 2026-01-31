# Movie Suggestion App - API Documentation

## GraphQL Endpoint

```
http://localhost:8080/api/graphql
```

## GraphiQL Interface (Development)

```
http://localhost:8080/api/graphiql
```

---

## Queries

### 1. Get Suggested Movies

Fetch a list of movies based on filters.

**Query:**
```graphql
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
```

**Variables:**
```json
{
  "genre": "Drama",
  "minRating": 8.0,
  "maxYear": 2020,
  "limit": 10
}
```

**Response:**
```json
{
  "data": {
    "suggestedMovies": [
      {
        "id": "1",
        "title": "The Shawshank Redemption",
        "description": "Two imprisoned men bond over a number of years...",
        "genre": "Drama",
        "rating": 9.3,
        "releaseYear": 1994,
        "posterUrl": "https://via.placeholder.com/300x450",
        "director": "Frank Darabont",
        "cast": ["Tim Robbins", "Morgan Freeman"]
      }
    ]
  }
}
```

### 2. Get Single Movie

Retrieve details for a specific movie.

**Query:**
```graphql
query GetMovie($id: ID!) {
  movie(id: $id) {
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
```

**Variables:**
```json
{
  "id": "1"
}
```

### 3. Get User Preferences

Fetch user's movie preferences, ratings, and watchlist.

**Query:**
```graphql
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
```

**Variables:**
```json
{
  "userId": "user-123"
}
```

**Response:**
```json
{
  "data": {
    "userPreferences": {
      "userId": "user-123",
      "favoriteGenres": ["Drama", "Sci-Fi"],
      "ratedMovies": [
        {
          "movieId": "1",
          "rating": 9.0,
          "ratedAt": "2024-01-30T10:30:00"
        }
      ],
      "watchedMovies": ["1", "3", "5"]
    }
  }
}
```

---

## Mutations

### 1. Rate a Movie

Submit a rating for a movie.

**Mutation:**
```graphql
mutation RateMovie(
  $userId: ID!
  $movieId: ID!
  $rating: Float!
) {
  rateMovie(
    userId: $userId
    movieId: $movieId
    rating: $rating
  ) {
    movieId
    rating
    ratedAt
  }
}
```

**Variables:**
```json
{
  "userId": "user-123",
  "movieId": "1",
  "rating": 4.5
}
```

**Response:**
```json
{
  "data": {
    "rateMovie": {
      "movieId": "1",
      "rating": 4.5,
      "ratedAt": "2024-01-30T10:35:20"
    }
  }
}
```

**Validation:**
- `rating` must be between 0 and 5
- `userId` and `movieId` are required
- Rating overwrites previous rating for same movie

### 2. Add to Watchlist

Add a movie to user's watchlist.

**Mutation:**
```graphql
mutation AddToWatchlist(
  $userId: ID!
  $movieId: ID!
) {
  addToWatchlist(
    userId: $userId
    movieId: $movieId
  ) {
    userId
    watchedMovies
  }
}
```

**Variables:**
```json
{
  "userId": "user-123",
  "movieId": "2"
}
```

**Response:**
```json
{
  "data": {
    "addToWatchlist": {
      "userId": "user-123",
      "watchedMovies": ["1", "3", "5", "2"]
    }
  }
}
```

**Notes:**
- Duplicate entries are automatically prevented
- Returns updated watchlist

---

## Error Responses

### Invalid Arguments

```json
{
  "errors": [
    {
      "message": "Invalid value for argument 'rating': value must be between 0 and 5",
      "extensions": {
        "classification": "BAD_REQUEST"
      }
    }
  ]
}
```

### Not Found

```json
{
  "errors": [
    {
      "message": "Movie with ID '999' not found",
      "extensions": {
        "classification": "NOT_FOUND"
      }
    }
  ]
}
```

### Server Error

```json
{
  "errors": [
    {
      "message": "Internal server error",
      "extensions": {
        "classification": "INTERNAL_ERROR"
      }
    }
  ]
}
```

---

## Filter Options

### Genre Filter

Available genres:
- Action
- Drama
- Crime
- Sci-Fi
- Romance
- Comedy
- Thriller
- Horror
- Adventure

### Rating Filter

- Range: 0.0 - 10.0
- Step: 0.1
- Default minimum: 0.0

### Year Filter

- Range: 1900 - current year
- Default: current year (no upper limit)

### Result Limit

- Range: 1 - 50
- Default: 10

---

## Best Practices

### 1. Caching

```javascript
// Apollo Client automatically caches results
// Set appropriate cache policies for your use case

const httpLink = new HttpLink({
  uri: 'http://localhost:8080/api/graphql',
  credentials: 'include',
});

const cache = new InMemoryCache({
  typePolicies: {
    Query: {
      fields: {
        suggestedMovies: {
          merge(existing, incoming) {
            return incoming;
          }
        }
      }
    }
  }
});
```

### 2. Error Handling

```javascript
const { data, error, loading } = useQuery(GET_SUGGESTED_MOVIES, {
  errorPolicy: 'all',
});

if (error) {
  console.error('GraphQL Error:', error.message);
  // Handle error appropriately
}
```

### 3. Pagination

For large datasets, use limit parameter:

```graphql
query GetMovies($limit: Int) {
  suggestedMovies(limit: $limit) {
    id
    title
  }
}
```

### 4. Batching Queries

Combine related queries when possible:

```graphql
query GetMovieAndPreferences($movieId: ID!, $userId: ID!) {
  movie(id: $movieId) {
    id
    title
    rating
  }
  userPreferences(userId: $userId) {
    userId
    favoriteGenres
  }
}
```

---

## Rate Limiting

Currently not enforced in development. In production:
- Recommended: 1000 requests per hour per user
- Burst limit: 100 requests per minute

---

## Performance Tips

1. **Use specific fields** in your query (avoid over-fetching)
2. **Implement pagination** for large result sets
3. **Cache frequently requested data** client-side
4. **Use lazy queries** for non-critical data
5. **Batch mutations** when possible

---

## Webhooks (Future Enhancement)

Planned for future versions:
- Movie update notifications
- User preference change alerts
- Recommendation triggers

---

## Support

For API issues:
1. Check the GraphiQL interface for schema details
2. Review error messages in browser console
3. Check service logs: `docker-compose logs`
4. Verify all services are running on correct ports

---

## Changelog

### Version 1.0.0 (2024-01-30)
- Initial release
- Movies service with suggestions
- User preferences service
- GraphQL federation gateway
- React frontend with Apollo Client
