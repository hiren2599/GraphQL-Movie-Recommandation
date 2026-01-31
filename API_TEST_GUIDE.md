# Movie Suggestion App - API Testing Guide

## ✅ Services Status
All 3 services are running:
- **Movies Service**: http://localhost:8081/movies/graphql
- **Preferences Service**: http://localhost:8082/preferences/graphql
- **GraphQL Gateway**: http://localhost:8080/api/graphql

---

## 🧪 Test the APIs Now

### Method 1: Browser GraphQL Explorer (Easiest)
Simply open these URLs in your browser - they have built-in GraphQL explorers:

1. **Gateway (Unified API)**: http://localhost:8080/api/graphql
2. **Movies Service**: http://localhost:8081/movies/graphql
3. **Preferences Service**: http://localhost:8082/preferences/graphql

### Method 2: Using cURL Commands

```bash
# Get suggested movies from Gateway
curl -X POST http://localhost:8080/api/graphql \
  -H "Content-Type: application/json" \
  -d '{
    "query": "query { suggestedMovies(genre: \"Drama\", limit: 5) { id title rating director } }"
  }'

# Get movies from Movies Service
curl -X POST http://localhost:8081/movies/graphql \
  -H "Content-Type: application/json" \
  -d '{
    "query": "query { suggestedMovies(limit: 3) { id title rating } }"
  }'

# Get user preferences
curl -X POST http://localhost:8082/preferences/graphql \
  -H "Content-Type: application/json" \
  -d '{
    "query": "query { userPreferences(userId: \"user123\") { userId favoriteGenres } }"
  }'

# Rate a movie (Mutation)
curl -X POST http://localhost:8082/preferences/graphql \
  -H "Content-Type: application/json" \
  -d '{
    "query": "mutation { rateMovie(userId: \"user123\", movieId: \"1\", rating: 9.0) { movieId rating ratedAt } }"
  }'
```

---

## 📊 Sample Data

### Available Movies (in Movies Service):
1. The Shawshank Redemption - Drama (9.3)
2. The Dark Knight - Action (9.0)
3. Inception - Sci-Fi (8.8)
4. Pulp Fiction - Crime (8.9)
5. Forrest Gump - Drama (8.8)
6. Interstellar - Sci-Fi (8.6)
7. The Matrix - Sci-Fi (8.7)
8. Goodfellas - Crime (8.7)
9. The Godfather - Crime (9.2)
10. Avatar - Sci-Fi (7.8)
11. The Avengers - Action (8.0)
12. Titanic - Romance (7.8)

---

## 🎯 Test Scenarios

### Test 1: Get All Drama Movies
```graphql
query {
  suggestedMovies(genre: "Drama") {
    id
    title
    rating
    director
  }
}
```

### Test 2: Get Top Rated Sci-Fi Movies
```graphql
query {
  suggestedMovies(genre: "Sci-Fi", minRating: 8.5, limit: 3) {
    id
    title
    rating
    releaseYear
  }
}
```

### Test 3: Get a Specific Movie
```graphql
query {
  movie(id: "1") {
    id
    title
    description
    rating
    director
    posterUrl
  }
}
```

### Test 4: Rate a Movie
```graphql
mutation {
  rateMovie(userId: "test_user", movieId: "1", rating: 9.5) {
    movieId
    rating
    ratedAt
  }
}
```

### Test 5: Add Movie to Watchlist
```graphql
mutation {
  addToWatchlist(userId: "test_user", movieId: "2") {
    userId
    watchedMovies
  }
}
```

### Test 6: Get User Preferences
```graphql
query {
  userPreferences(userId: "test_user") {
    userId
    favoriteGenres
    watchedMovies
    ratedMovies {
      movieId
      rating
      ratedAt
    }
  }
}
```

---

## 🔄 Architecture

```
┌─────────────────────────────────────────────┐
│         React Frontend (Port 3000)          │
│       (Starting - npm install in progress)  │
└──────────────────┬──────────────────────────┘
                   │
     ┌─────────────┴──────────────┐
     │                            │
     ▼                            ▼
┌──────────────────┐    ┌─────────────────────┐
│ GraphQL Gateway  │    │ Direct Service URLs │
│ (Port 8080)      │    │                     │
│ /api/graphql     │    │ Movies: 8081        │
│                  │    │ Prefs: 8082         │
└────────┬─────────┘    └─────────────────────┘
         │
    ┌────┴─────────────────────────┐
    │                              │
    ▼                              ▼
┌──────────────────┐    ┌──────────────────────┐
│ Movies Service   │    │ Preferences Service  │
│ (Port 8081)      │    │ (Port 8082)          │
│                  │    │                      │
│ • Movie data     │    │ • User ratings       │
│ • Suggestions    │    │ • Watchlist          │
│ • Filtering      │    │ • Preferences        │
└────────┬─────────┘    └──────────┬───────────┘
         │                         │
    ┌────┴─────────────────────────┴────┐
    │                                   │
    ▼                                   ▼
┌──────────────┐            ┌──────────────────┐
│ H2 Database  │            │ H2 Database      │
│ (Movies)     │            │ (Preferences)    │
└──────────────┘            └──────────────────┘
```

---

## ✨ Next Steps

1. **Test APIs Now**: Open http://localhost:8080/api/graphql in your browser
2. **Wait for Frontend**: React app is installing (usually 2-3 more minutes)
3. **Use the UI**: Once ready, access http://localhost:3000

---

## 📝 Notes

- All services use **H2 in-memory databases** (data reset on restart)
- **GraphQL Explorer** is built into Spring Boot 3.2+ and available at the `/graphql` endpoints
- The **Gateway** at port 8080 provides a unified API for both services
- All services are running **locally without Docker**

Happy testing! 🚀
