# Project Structure Summary

## Complete Project Layout

```
movie-suggestion-app/
│
├── backend/                          # Java/Spring Boot backend
│   ├── gateway/                      # GraphQL Federation Gateway (Port 8080)
│   │   ├── src/main/java/com/movieapp/gateway/
│   │   │   ├── GatewayApplication.java
│   │   │   └── config/
│   │   │       └── GraphQLConfig.java
│   │   ├── src/main/resources/
│   │   │   ├── graphql/
│   │   │   │   └── schema.graphql
│   │   │   └── application.yml
│   │   └── pom.xml
│   │
│   ├── movies-service/               # Movies Microservice (Port 8081)
│   │   ├── src/main/java/com/movieapp/movies/
│   │   │   ├── MoviesServiceApplication.java
│   │   │   ├── model/
│   │   │   │   └── Movie.java
│   │   │   ├── repository/
│   │   │   │   └── MovieRepository.java
│   │   │   ├── service/
│   │   │   │   └── MovieService.java
│   │   │   ├── graphql/
│   │   │   │   └── MovieResolver.java
│   │   │   └── config/
│   │   │       └── DataInitializer.java
│   │   ├── src/main/resources/
│   │   │   ├── graphql/
│   │   │   │   └── schema.graphql
│   │   │   └── application.yml
│   │   └── pom.xml
│   │
│   ├── preferences-service/          # User Preferences Microservice (Port 8082)
│   │   ├── src/main/java/com/movieapp/preferences/
│   │   │   ├── PreferencesServiceApplication.java
│   │   │   ├── model/
│   │   │   │   ├── UserPreferences.java
│   │   │   │   └── RatedMovie.java
│   │   │   ├── repository/
│   │   │   │   └── UserPreferencesRepository.java
│   │   │   ├── service/
│   │   │   │   └── PreferencesService.java
│   │   │   ├── graphql/
│   │   │   │   └── PreferencesResolver.java
│   │   │   └── config/ (if needed)
│   │   ├── src/main/resources/
│   │   │   ├── graphql/
│   │   │   │   └── schema.graphql
│   │   │   └── application.yml
│   │   └── pom.xml
│   │
│   ├── pom.xml                       # Parent POM (defines modules)
│   └── Dockerfile                    # Multi-stage Docker build
│
├── frontend/                         # React Frontend
│   ├── src/
│   │   ├── components/
│   │   │   ├── MovieCard.js
│   │   │   ├── MovieCard.css
│   │   │   ├── SearchForm.js
│   │   │   └── SearchForm.css
│   │   ├── App.js
│   │   ├── App.css
│   │   ├── index.js
│   │   ├── index.css
│   │   ├── apolloClient.js           # Apollo Client configuration
│   │   └── queries.js                # GraphQL queries/mutations
│   ├── public/
│   │   └── index.html
│   ├── package.json
│   ├── Dockerfile
│   └── .gitignore
│
├── docker-compose.yml                # Docker Compose orchestration
├── .gitignore                        # Git ignore rules
├── .env.example                      # Environment variables template
├── setup.sh                          # Linux/Mac setup script
├── setup.bat                         # Windows setup script
├── README.md                         # Main documentation
├── DEPLOYMENT.md                     # Deployment guide
├── API.md                            # API documentation
└── ARCHITECTURE.md                   # Architecture overview
```

## Key Components

### Backend Architecture

#### 1. **Gateway Service**
- **Port:** 8080
- **Purpose:** Apollo Federation gateway that routes requests to microservices
- **Technology:** Spring Boot + Spring GraphQL
- **Features:**
  - Single entry point for all GraphQL queries
  - Automatic schema composition from subgraphs
  - Request routing to appropriate services

#### 2. **Movies Service**
- **Port:** 8081
- **Purpose:** Manages movie data and recommendations
- **Database:** H2 (in-memory, can be replaced with PostgreSQL)
- **Key Features:**
  - Movie suggestions based on filters
  - Genre-based filtering
  - Rating and year-based filtering
  - Pre-populated with 12 sample movies
- **Entities:**
  - `Movie`: Title, description, genre, rating, releaseYear, posterUrl, director, cast

#### 3. **Preferences Service**
- **Port:** 8082
- **Purpose:** Manages user preferences, ratings, and watchlist
- **Database:** H2 (in-memory)
- **Key Features:**
  - User profile management
  - Movie rating system (1-5 scale)
  - Watchlist management
  - Favorite genres tracking
- **Entities:**
  - `UserPreferences`: userId, favoriteGenres, ratedMovies, watchedMovies
  - `RatedMovie`: movieId, rating, ratedAt

### Frontend Architecture

#### 1. **App Component** ([App.js](frontend/src/App.js))
- Main application component
- Manages filters state
- Handles Apollo queries and mutations
- Orchestrates MovieCard and SearchForm components

#### 2. **SearchForm Component** ([SearchForm.js](frontend/src/components/SearchForm.js))
- Genre selection dropdown
- Minimum rating slider (0-10)
- Release year input
- Result limit input
- Reset and search buttons
- Form validation

#### 3. **MovieCard Component** ([MovieCard.js](frontend/src/components/MovieCard.js))
- Movie details display
- Rating badge
- Cast and director information
- Movie rating dropdown (1-5 stars)
- Add to watchlist button
- Responsive card layout

#### 4. **Apollo Client** ([apolloClient.js](frontend/src/apolloClient.js))
- Configured to connect to gateway at `http://localhost:8080/api/graphql`
- InMemoryCache for client-side caching
- Credentials included for authentication (future use)

### Database Schema

#### Movies Service (H2)
```sql
CREATE TABLE movies (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  description TEXT,
  genre VARCHAR(100) NOT NULL,
  rating DOUBLE NOT NULL,
  release_year INT NOT NULL,
  poster_url VARCHAR(500),
  director VARCHAR(255)
);

CREATE TABLE movie_cast (
  movie_id BIGINT,
  cast VARCHAR(255)
);
```

#### Preferences Service (H2)
```sql
CREATE TABLE user_preferences (
  user_id VARCHAR(255) PRIMARY KEY,
  favorite_genres VARCHAR(255)
);

CREATE TABLE rated_movies (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id VARCHAR(255),
  movie_id VARCHAR(255),
  rating DOUBLE,
  rated_at TIMESTAMP
);

CREATE TABLE watchlist (
  user_id VARCHAR(255),
  watched_movies VARCHAR(255)
);
```

## Technologies Used

### Backend
- **Language:** Java 17
- **Framework:** Spring Boot 3.2.0
- **GraphQL:** Spring GraphQL 1.2.0 + Apollo Federation 4.0.1
- **ORM:** JPA/Hibernate
- **Database:** H2 (development), PostgreSQL (production-ready)
- **Build Tool:** Maven 3.9
- **API Documentation:** GraphiQL

### Frontend
- **Library:** React 18
- **Language:** JavaScript (ES6+)
- **State Management:** Apollo Client 3.8
- **HTTP Client:** Apollo Link HTTP
- **Styling:** CSS3
- **Node Version:** 18+
- **Package Manager:** npm

### DevOps & Deployment
- **Containerization:** Docker
- **Orchestration:** Docker Compose
- **CI/CD Ready:** GitHub Actions compatible
- **Production Ready:** Supports AWS ECS, Kubernetes

## Data Flow

```
┌─────────────────────────────────────────────────────────┐
│                    React Frontend                        │
│              (Port 3000 - localhost:3000)               │
└────────────────────────┬────────────────────────────────┘
                         │
                 GraphQL Query/Mutation
                         │
                         ▼
┌─────────────────────────────────────────────────────────┐
│              GraphQL Gateway (Apollo)                    │
│              (Port 8080 - localhost:8080)               │
└────┬──────────────────────────────────────────┬─────────┘
     │                                          │
  Subgraph                                  Subgraph
  Request                                   Request
     │                                          │
     ▼                                          ▼
┌──────────────────────┐             ┌──────────────────────┐
│   Movies Service     │             │ Preferences Service  │
│ (Port 8081)          │             │ (Port 8082)          │
│                      │             │                      │
│ - Movie Schema       │             │ - User Schema        │
│ - Resolvers          │             │ - Resolvers          │
│ - H2 Database        │             │ - H2 Database        │
└──────────────────────┘             └──────────────────────┘
```

## Communication Pattern

1. **User interacts with frontend** → SearchForm component
2. **Frontend sends GraphQL query** → Apollo Client
3. **Apollo Client sends to gateway** → http://localhost:8080/api/graphql
4. **Gateway receives query** → Apollo Federation
5. **Gateway composes schema** → Merges subgraph schemas
6. **Gateway routes to services:**
   - Movies queries → Movies Service
   - Preferences queries → Preferences Service
7. **Services execute queries** → Database
8. **Services return data** → Gateway
9. **Gateway combines responses** → Sends to client
10. **Apollo Client caches** → Displays in React components

## API Communication

### Single GraphQL Endpoint
```
POST http://localhost:8080/api/graphql
```

### GraphiQL Interface
```
GET http://localhost:8080/api/graphiql
```

### Example Query Structure
```graphql
query {
  suggestedMovies(genre: "Drama", limit: 10) {
    id
    title
    rating
  }
  userPreferences(userId: "user-123") {
    favoriteGenres
    ratedMovies {
      movieId
      rating
    }
  }
}
```

## Sample Data Initialization

The Movies Service includes 12 pre-loaded movies in DataInitializer:
1. The Shawshank Redemption (Drama, 9.3)
2. The Dark Knight (Action, 9.0)
3. Inception (Sci-Fi, 8.8)
4. Pulp Fiction (Crime, 8.9)
5. Forrest Gump (Drama, 8.8)
6. Interstellar (Sci-Fi, 8.6)
7. The Matrix (Sci-Fi, 8.7)
8. Goodfellas (Crime, 8.7)
9. The Godfather (Crime, 9.2)
10. Avatar (Sci-Fi, 7.8)
11. The Avengers (Action, 8.0)
12. Titanic (Romance, 7.8)

## Configuration Files

### Backend Configuration
- [gateway/application.yml](backend/gateway/src/main/resources/application.yml)
- [movies-service/application.yml](backend/movies-service/src/main/resources/application.yml)
- [preferences-service/application.yml](backend/preferences-service/src/main/resources/application.yml)

### Frontend Configuration
- [apolloClient.js](frontend/src/apolloClient.js) - Apollo Client setup
- [package.json](frontend/package.json) - Dependencies

### Environment Variables
- [.env.example](.env.example) - Template for environment variables

## Running the Application

### Quick Start
```bash
# Windows
./setup.bat

# Linux/Mac
./setup.sh
```

### Docker
```bash
docker-compose up --build
```

### Manual
```bash
# Terminal 1 - Movies Service
cd backend/movies-service && mvn spring-boot:run

# Terminal 2 - Preferences Service
cd backend/preferences-service && mvn spring-boot:run

# Terminal 3 - Gateway
cd backend/gateway && mvn spring-boot:run

# Terminal 4 - Frontend
cd frontend && npm install && npm start
```

## Testing Access

After starting the application:

1. **Frontend:** http://localhost:3000
2. **GraphiQL:** http://localhost:8080/api/graphiql
3. **Movies Service:** http://localhost:8081/movies/graphiql
4. **Preferences Service:** http://localhost:8082/preferences/graphiql
5. **Health Check:** http://localhost:8080/api/actuator/health
