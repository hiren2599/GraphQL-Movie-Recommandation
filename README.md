# 🎬 GraphQL Movie Recommendation App

A full-stack microservices application for movie recommendations built with **Spring Boot GraphQL** backend and **React Apollo Client** frontend.

## ⚡ Quick Start

```bash
# Clone repository
git clone https://github.com/hiren2599/GraphQL-Movie-Recommandation.git
cd GraphQL-Movie-Recommandation

# Start with Docker (Recommended)
docker-compose up --build

# Or run locally
npm install && npm start  # Frontend (port 3000)
mvn spring-boot:run       # Backend services
```

## 🎯 Features

✅ **Movie Search & Filtering** - Find movies by genre, rating, release year  
✅ **User Ratings** - Rate movies and track preferences  
✅ **Watchlist** - Build and manage your watchlist  
✅ **GraphQL API** - Type-safe, efficient data queries  
✅ **CORS Enabled** - Seamless frontend-backend communication  
✅ **Production Ready** - Error handling, logging, authentication ready  

## 🏗️ Architecture

```
Frontend (React)              Backend Services
http://localhost:3000         
       ↓                       ├─ Movies Service (8081)
    ┌─────────────────────────┤
    │ Apollo Client           ├─ Preferences Service (8082)
    └────┬────────────────────┤
         │ GraphQL Queries    └─ Gateway (8083)
         ▼
   GraphQL Endpoint
```

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| **Frontend** | React 18, Apollo Client 3.8, CSS3 |
| **Backend** | Spring Boot 3.2, GraphQL, Java 17 |
| **Database** | H2 (in-memory) |
| **Build** | Maven 3.9, npm 11.6 |
| **DevOps** | Docker, Docker Compose |

## 📦 Prerequisites

- **Java 17+** - [Download](https://adoptium.net/)
- **Maven 3.9+** - [Download](https://maven.apache.org/)
- **Node.js 20+** - [Download](https://nodejs.org/)
- **Docker** (Optional) - [Download](https://docker.com/)

Verify installation:
```bash
java -version
mvn -version
node --version
npm --version
```

## 💻 Installation

### Local Setup

**1. Clone the repository**
```bash
git clone https://github.com/hiren2599/GraphQL-Movie-Recommandation.git
cd GraphQL-Movie-Recommandation
```

**2. Setup Backend**
```bash
cd backend
mvn clean install
```

**3. Setup Frontend**
```bash
cd frontend
npm install
```

## 🚀 Running Services

### Option 1: Docker Compose (Easiest)
```bash
docker-compose up --build
```

### Option 2: Local Terminals

**Terminal 1 - Movies Service**
```bash
cd backend/movies-service
mvn spring-boot:run
# Runs on: http://localhost:8081
```

**Terminal 2 - Preferences Service**
```bash
cd backend/preferences-service
mvn spring-boot:run
# Runs on: http://localhost:8082
```

**Terminal 3 - Gateway (Optional)**
```bash
cd backend/gateway
mvn spring-boot:run
# Runs on: http://localhost:8083
```

**Terminal 4 - Frontend**
```bash
cd frontend
npm start
# Runs on: http://localhost:3000
```

## 📡 API Usage

### GraphQL Endpoints

| Service | URL |
|---------|-----|
| Movies | `http://localhost:8081/graphql` |
| Preferences | `http://localhost:8082/graphql` |
| Gateway | `http://localhost:8083/api/graphql` |

### Example Queries

**Get Movie Suggestions**
```graphql
query {
  suggestedMovies(genre: "Action", limit: 10) {
    id
    title
    genre
    rating
    releaseYear
  }
}
```

**Get User Preferences**
```graphql
query {
  userPreferences(userId: "user-1") {
    userId
    favoriteGenres
    ratedMovies {
      movieId
      rating
    }
  }
}
```

**Rate a Movie**
```graphql
mutation {
  rateMovie(userId: "user-1", movieId: "1", rating: 4.5) {
    movieId
    rating
    ratedAt
  }
}
```

## 🧪 Use Cases & Testing

### Test Scenario 1: Browse Movies
1. Open http://localhost:3000
2. Use search filters (genre, rating, year)
3. View movie details

### Test Scenario 2: Rate Movies
1. Click rate button on any movie
2. Select rating (1-5 stars)
3. Verify in user preferences

### Test Scenario 3: Build Watchlist
1. Click "Add to Watchlist"
2. View watchlist in preferences
3. Remove or rate from watchlist

### GraphQL Testing
- Visit GraphQL playground at any endpoint:
  - `http://localhost:8081/graphql`
  - `http://localhost:8082/graphql`
  - `http://localhost:8083/api/graphql`

## 📁 Project Structure

```
GraphQL-Movie-Recommandation/
├── frontend/                          # React application
│   ├── src/
│   │   ├── components/               # React components
│   │   ├── queries.js                # GraphQL queries
│   │   ├── apolloClient.js           # Apollo configuration
│   │   └── App.js
│   └── package.json
│
├── backend/                           # Spring Boot services
│   ├── movies-service/               # Movie management
│   ├── preferences-service/          # User preferences
│   ├── gateway/                      # GraphQL gateway
│   └── pom.xml                       # Maven parent config
│
├── docker-compose.yml                # Docker orchestration
├── README.md                         # This file
└── LICENSE
```

## 🔧 Configuration

### CORS Settings
All services allow CORS from:
- `http://localhost:3000` (Frontend)
- `http://localhost:5173` (Development)
- `http://localhost:8081-8083` (Other services)

### Database
- **Type**: H2 (in-memory)
- **Auto-creation**: Enabled
- **Console**: `http://localhost:*/h2-console`

## 📚 Documentation

- [API Reference](API.md) - Detailed GraphQL API documentation
- [Architecture](ARCHITECTURE.md) - System design and components
- [Deployment Guide](DEPLOYMENT.md) - Production deployment
- [Contributing](CONTRIBUTING.md) - How to contribute

## 🤝 Contributing

We welcome contributions! Please see [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

## 📝 License

This project is licensed under the MIT License - see [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

- **Hiren** - Initial implementation

## 🙋 Support

For issues and questions:
1. Check [API documentation](API.md)
2. Review [Troubleshooting section](DEPLOYMENT.md)
3. Open a GitHub issue with details

## 🗺️ Roadmap

- [ ] User authentication (JWT)
- [ ] Movie reviews and comments
- [ ] Recommendation engine (ML-based)
- [ ] Real-time notifications
- [ ] Mobile app

---

**Happy coding! 🚀** Feel free to fork and star if you find this useful!
