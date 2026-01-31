# 🎬 Movie Suggestion App

A modern, full-stack microservices application for managing and suggesting movies. Built with **Spring Boot GraphQL** backend services and **React Apollo Client** frontend, featuring a federated GraphQL gateway architecture.

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Use Cases & Testing](#use-cases--testing)
- [CORS Configuration](#cors-configuration)
- [Troubleshooting](#troubleshooting)
- [Project Structure](#project-structure)

## 🎯 Overview

The Movie Suggestion App is a demonstration of modern web development practices using microservices architecture. It showcases:

- **Microservices Design**: Independent services for movies and user preferences
- **GraphQL API**: Type-safe, efficient data querying
- **Federation Gateway**: Unified API layer for aggregating services
- **Reactive Stack**: Spring WebFlux for high-performance async processing
- **CORS-Enabled**: Frontend seamlessly communicates with backend services
- **In-Memory Database**: H2 database for instant development without setup

### Key Features

✅ **Movie Discovery** - Search and filter movies by genre, rating, and release year  
✅ **User Preferences** - Track favorite genres and rated movies  
✅ **Watchlist Management** - Add movies to watchlist and rate them  
✅ **Real-time GraphQL** - Efficient queries with Apollo Client  
✅ **Production-Ready** - CORS, error handling, logging  

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│         React Frontend (Port 3000)      │
│       Apollo Client GraphQL              │
└────────────────┬────────────────────────┘
                 │
    ┌────────────┼────────────┐
    │            │            │
    ▼            ▼            ▼
┌────────┐  ┌────────────┐  ┌──────────┐
│Movies  │  │Preferences │  │ Gateway  │
│Service │  │  Service   │  │ (Optional)
│8081    │  │   8082     │  │  8083    │
└────────┘  └────────────┘  └──────────┘
```

**Services:**
- **Movies Service** (Port 8081): Manages movie catalog, suggestions, and search
- **Preferences Service** (Port 8082): Handles user preferences, ratings, watchlists
- **Gateway Service** (Port 8083): Optional federated GraphQL gateway for unified queries

## 🛠️ Tech Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **API**: GraphQL with Spring GraphQL
- **Database**: H2 (in-memory)
- **Build Tool**: Maven 3.9.12
- **Web Framework**: Spring WebFlux (Reactive)

### Frontend
- **Library**: React 18
- **GraphQL Client**: Apollo Client 3.8
- **Node.js**: 24.13.0
- **npm**: 11.6.2

### DevOps
- **Docker**: Docker & Docker Compose available
- **Version Control**: Git

## 📦 Prerequisites

Before getting started, ensure you have:

- **Java 17+**: [Download OpenJDK](https://adoptium.net/)
- **Maven 3.9+**: [Download Maven](https://maven.apache.org/download.cgi)
- **Node.js 20+**: [Download Node.js](https://nodejs.org/)
- **npm 10+**: Comes with Node.js

**Verify installations:**
```bash
java -version
mvn -version
node --version
npm --version
```

## 💻 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/movie-suggestion-app.git
cd movie-suggestion-app
```

### 2. Setup Backend

```bash
cd backend

# Build all services
mvn clean install

# Or build specific service
cd movies-service
mvn clean install
```

### 3. Setup Frontend

```bash
cd frontend

# Install dependencies
npm install
```

## 🚀 Running the Application

### Option 1: Manual Run (Recommended for Development)

**Terminal 1 - Movies Service:**
```bash
cd backend/movies-service
mvn spring-boot:run
# Service running at http://localhost:8081/graphql
```

**Terminal 2 - Preferences Service:**
```bash
cd backend/preferences-service
mvn spring-boot:run
# Service running at http://localhost:8082/graphql
```

**Terminal 3 - Frontend:**
```bash
cd frontend
npm start
# App running at http://localhost:3000
```

**Terminal 4 - Gateway (Optional):**
```bash
cd backend/gateway
mvn spring-boot:run
# Gateway running at http://localhost:8083/api/graphql
```

### Option 2: Docker Compose (One Command)

```bash
docker-compose up --build
```

This will start:
- Movies Service on port 8081
- Preferences Service on port 8082
- Gateway on port 8083
- React Frontend on port 3000

### Option 3: Windows Batch Script

```bash
./START_SERVICES.bat
```

## 📡 API Documentation

### Movies Service

**Endpoint:** `http://localhost:8081/graphql`  
**GraphiQL UI:** `http://localhost:8081/graphiql`

#### Queries

**Get Suggested Movies:**
```graphql
query {
  suggestedMovies(
    genre: "Action"
    minRating: 7.0
    maxYear: 2024
    limit: 10
  ) {
    id
    title
    description
    genre
    rating
    releaseYear
    posterUrl
    director
    castMembers
  }
}
```

**Get Single Movie:**
```graphql
query {
  movie(id: "1") {
    id
    title
    description
    genre
    rating
    releaseYear
    posterUrl
    director
    castMembers
  }
}
```

### Preferences Service

**Endpoint:** `http://localhost:8082/graphql`  
**GraphiQL UI:** `http://localhost:8082/graphiql`

#### Queries

**Get User Preferences:**
```graphql
query {
  userPreferences(userId: "user-123") {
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

#### Mutations

**Rate a Movie:**
```graphql
mutation {
  rateMovie(
    userId: "user-123"
    movieId: "1"
    rating: 8.5
  ) {
    movieId
    rating
    ratedAt
  }
}
```

**Add to Watchlist:**
```graphql
mutation {
  addToWatchlist(
    userId: "user-123"
    movieId: "1"
  ) {
    userId
    watchedMovies
  }
}
```

### Gateway Service (Unified API)

**Endpoint:** `http://localhost:8083/api/graphql`  
**GraphiQL UI:** `http://localhost:8083/api/graphiql`

All queries and mutations from both services are available through the gateway.

## 🧪 Use Cases & Testing

### Use Case 1: Discover Movies by Genre

**Objective:** Find top-rated action movies  
**Steps:**
1. Open GraphiQL at `http://localhost:8081/graphiql`
2. Execute query:
```graphql
query {
  suggestedMovies(genre: "Action", minRating: 7.5, limit: 5) {
    id
    title
    rating
    director
  }
}
```
3. Browse returned movies

### Use Case 2: Rate and Review Movies

**Objective:** Rate a movie and track personal preferences  
**Steps:**
1. Open GraphiQL at `http://localhost:8082/graphiql`
2. Execute mutation to rate:
```graphql
mutation {
  rateMovie(userId: "john-doe", movieId: "42", rating: 9.0) {
    movieId
    rating
    ratedAt
  }
}
```
3. Query your preferences:
```graphql
query {
  userPreferences(userId: "john-doe") {
    favoriteGenres
    ratedMovies {
      movieId
      rating
    }
  }
}
```

### Use Case 3: Build a Watchlist

**Objective:** Create and manage a personal watchlist  
**Steps:**
1. Open GraphiQL at `http://localhost:8082/graphiql`
2. Add movies to watchlist:
```graphql
mutation {
  addToWatchlist(userId: "john-doe", movieId: "12") {
    userId
    watchedMovies
  }
}
```
3. View complete watchlist:
```graphql
query {
  userPreferences(userId: "john-doe") {
    watchedMovies
  }
}
```

### Use Case 4: Frontend Integration

**Objective:** Test complete application flow  
**Steps:**
1. Open frontend at `http://localhost:3000`
2. Search for movies (Movies Service auto-completes)
3. Click on a movie to view details
4. Rate the movie (Preferences Service stores rating)
5. Add to watchlist
6. View your profile/preferences

### Use Case 5: Cross-Service Query via Gateway

**Objective:** Get all data from unified endpoint  
**Steps:**
1. Open GraphiQL at `http://localhost:8083/api/graphql`
2. Execute combined query:
```graphql
query {
  suggestedMovies(limit: 3) {
    id
    title
    rating
  }
  userPreferences(userId: "john-doe") {
    favoriteGenres
    ratedMovies {
      movieId
      rating
    }
  }
}
```

## 🔐 CORS Configuration

All backend services are configured to accept requests from:

```
✅ http://localhost:3000 (React Frontend)
✅ http://localhost:5173 (Vite Dev Server)
✅ http://127.0.0.1:3000
✅ http://127.0.0.1:5173
✅ http://localhost:8081
✅ http://localhost:8082
✅ http://localhost:8083
```

**Allowed Methods:** GET, POST, PUT, DELETE, PATCH, OPTIONS  
**Credentials:** Enabled  
**Max Age:** 3600 seconds

If you need to add more origins, update `application.yml` in each service:

```yaml
spring:
  graphql:
    cors:
      allowed-origins:
        - "http://localhost:3000"
        - "http://your-domain.com"
      allowed-methods: GET, POST, PUT, DELETE, OPTIONS, PATCH
      allow-credentials: true
      max-age: 3600
```

## 🔧 Troubleshooting

### Issue: "CORS error" from Frontend

**Solution:**
1. Verify all backend services are running on correct ports
2. Check Apollo Client endpoint in `frontend/src/apolloClient.js`
3. Ensure CORS configuration is present in service `application.yml`
4. Check browser console for specific origin mismatch

### Issue: GraphQL endpoint returns 404

**Solution:**
1. Verify GraphQL schema exists at `src/main/resources/graphql/schema.graphql`
2. Restart the service
3. Check logs for schema parsing errors
4. Ensure resolvers have `@Controller` and `@QueryMapping` annotations

### Issue: Services not starting

**Solution:**
1. Verify Java 17+ is installed: `java -version`
2. Check Maven is in PATH: `mvn -version`
3. Kill any processes on ports 8081, 8082, 8083: `netstat -ano | findstr :808`
4. Clear Maven cache: `mvn clean`
5. Review service logs for specific errors

### Issue: Frontend npm dependencies fail

**Solution:**
```bash
cd frontend
rm -rf node_modules package-lock.json
npm install
npm start
```

### Issue: H2 Database Connection Error

**Solution:**
1. H2 is in-memory, so data persists only during service runtime
2. Restart service to reset database
3. Check `application.yml` has correct datasource URL: `jdbc:h2:mem:moviedb`

## 📂 Project Structure

```
movie-suggestion-app/
├── backend/
│   ├── pom.xml (Parent POM)
│   ├── movies-service/
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/com/movieapp/movies/
│   │   │   │   │   ├── config/
│   │   │   │   │   ├── graphql/MovieResolver.java
│   │   │   │   │   ├── model/Movie.java
│   │   │   │   │   ├── service/MovieService.java
│   │   │   │   │   └── repository/MovieRepository.java
│   │   │   │   └── resources/
│   │   │   │       ├── application.yml
│   │   │   │       └── graphql/schema.graphql
│   │   └── pom.xml
│   ├── preferences-service/
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/com/movieapp/preferences/
│   │   │   │   │   ├── config/
│   │   │   │   │   ├── graphql/PreferencesResolver.java
│   │   │   │   │   ├── model/UserPreferences.java
│   │   │   │   │   ├── service/PreferencesService.java
│   │   │   │   │   └── repository/UserPreferencesRepository.java
│   │   │   │   └── resources/
│   │   │   │       ├── application.yml
│   │   │   │       └── graphql/schema.graphql
│   │   └── pom.xml
│   └── gateway/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/movieapp/gateway/
│       │   │   │   ├── config/GraphQLConfig.java
│       │   │   │   └── resolver/GatewayResolver.java
│       │   │   └── resources/
│       │   │       ├── application.yml
│       │   │       └── graphql/schema.graphql
│       └── pom.xml
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   │   ├── MovieCard.js
│   │   │   └── SearchForm.js
│   │   ├── App.js
│   │   ├── apolloClient.js
│   │   ├── queries.js
│   │   └── index.js
│   ├── package.json
│   └── .env.local
├── docker-compose.yml
├── .gitignore
├── README.md
└── START_SERVICES.bat
```

## 🚢 Deployment

### Docker

Build and push to registry:
```bash
docker-compose build
docker tag movie-suggestion-app:latest yourusername/movie-suggestion-app:latest
docker push yourusername/movie-suggestion-app:latest
```

Run on production:
```bash
docker-compose -f docker-compose.yml up -d
```

### Kubernetes (Optional)

Helm charts available in `/k8s` directory:
```bash
helm install movie-app ./k8s/helm-chart
```

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📞 Support

For issues, questions, or suggestions:
- Open an [Issue](https://github.com/yourusername/movie-suggestion-app/issues)
- Start a [Discussion](https://github.com/yourusername/movie-suggestion-app/discussions)

## 🙏 Acknowledgments

- Spring Boot and GraphQL communities
- React and Apollo Client teams
- Contributors and testers

---

**Built with ❤️ using Spring Boot, GraphQL, and React**
#   G r a p h Q L - M o v i e - R e c o m m a n d a t i o n  
 "# GraphQL-Movie-Recommandation" 
