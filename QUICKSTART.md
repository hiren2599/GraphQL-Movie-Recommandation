# Quick Reference Guide

## 🚀 Quick Start

### Windows
```bash
./setup.bat
```

### Linux/Mac
```bash
chmod +x setup.sh
./setup.sh
```

### Docker
```bash
docker-compose up --build
```

---

## 📋 Port Reference

| Service | Port | URL | Purpose |
|---------|------|-----|---------|
| Frontend | 3000 | http://localhost:3000 | React App |
| Gateway | 8080 | http://localhost:8080/api/graphql | GraphQL API |
| Movies | 8081 | http://localhost:8081/movies/graphql | Movie Data |
| Preferences | 8082 | http://localhost:8082/preferences/graphql | User Data |
| Gateway GraphiQL | 8080 | http://localhost:8080/api/graphiql | API Explorer |
| Movies GraphiQL | 8081 | http://localhost:8081/movies/graphiql | Service Explorer |
| Prefs GraphiQL | 8082 | http://localhost:8082/preferences/graphiql | Service Explorer |
| Health Check | 8080 | http://localhost:8080/api/actuator/health | Service Status |

---

## 🔧 Build Commands

### Backend
```bash
# Full build
cd backend && mvn clean install

# Build specific service
cd backend/movies-service && mvn clean package

# Skip tests
mvn clean install -DskipTests
```

### Frontend
```bash
# Install dependencies
cd frontend && npm install

# Build production
npm run build

# Start dev server
npm start

# Run tests
npm test
```

---

## 🐳 Docker Commands

### Build Images
```bash
docker-compose build
```

### Start Services
```bash
docker-compose up
```

### Start in Background
```bash
docker-compose up -d
```

### Stop Services
```bash
docker-compose down
```

### View Logs
```bash
docker-compose logs -f gateway
docker-compose logs -f movies-service
docker-compose logs -f preferences-service
```

### Clean Everything
```bash
docker-compose down -v
```

---

## 📁 Key Files to Edit

### Add More Movies
Edit: `backend/movies-service/src/main/java/com/movieapp/movies/service/MovieService.java`
Method: `initializeSampleData()`

### Add Genres
Edit: `frontend/src/components/SearchForm.js`
Variable: `GENRES`

### Change API Endpoint
Edit: `frontend/src/apolloClient.js`
Variable: `uri`

### Database Configuration
Edit: `backend/*/src/main/resources/application.yml`

---

## 🧪 Testing GraphQL

### Using GraphiQL
1. Open http://localhost:8080/api/graphiql
2. Write query
3. Press play button
4. View results

### Example Query
```graphql
query {
  suggestedMovies(genre: "Drama", limit: 5) {
    id
    title
    rating
  }
}
```

### Example Mutation
```graphql
mutation {
  rateMovie(userId: "user-123", movieId: "1", rating: 4.5) {
    movieId
    rating
  }
}
```

---

## 🔍 Troubleshooting

### Port Already in Use
```bash
# Find process using port
lsof -i :8080  # macOS/Linux
netstat -ano | findstr :8080  # Windows

# Kill process
kill -9 PID  # macOS/Linux
taskkill /PID PID /F  # Windows
```

### Services Not Connecting
1. Check all services are running: `docker-compose ps`
2. View logs: `docker-compose logs`
3. Verify ports are correct
4. Restart services: `docker-compose restart`

### GraphQL Errors
1. Check GraphiQL at http://localhost:8080/api/graphiql
2. Verify schema is valid
3. Check service logs for errors
4. Verify all services are running

### Frontend Not Loading Data
1. Open browser DevTools (F12)
2. Check Console tab for errors
3. Check Network tab for API calls
4. Verify API endpoint in apolloClient.js

---

## 📚 Documentation

- [README.md](README.md) - Main documentation
- [ARCHITECTURE.md](ARCHITECTURE.md) - System architecture
- [DEPLOYMENT.md](DEPLOYMENT.md) - Deployment guide
- [API.md](API.md) - API reference
- [QUICKSTART.md](QUICKSTART.md) - This file

---

## 🚀 Next Steps

1. **Start the application**
2. **Open http://localhost:3000**
3. **Use the form to filter movies**
4. **Rate movies and add to watchlist**
5. **Explore GraphiQL interface**

---

## 📞 Support

For issues:
1. Check logs: `docker-compose logs`
2. Verify ports are available
3. Ensure all services are running
4. Review documentation files

---

## 💡 Tips

- **Development:** Use docker-compose for full stack
- **Testing APIs:** Use GraphiQL interface
- **Production:** Update application.yml with real database
- **Performance:** Implement caching and pagination
- **Scaling:** Use multiple gateway instances with load balancer

---

## Version Information

- Java: 17+
- Node.js: 18+
- Maven: 3.9+
- Docker: 20.10+
- Docker Compose: 2.0+

---

Last Updated: 2024-01-30
