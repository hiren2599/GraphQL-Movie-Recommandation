# Movie Suggestion App - Services Configuration

## ✅ All Services Running with CORS Enabled

### Service Ports & Endpoints

#### 🌐 Frontend (React)
- **Port**: 3000
- **URL**: http://localhost:3000
- **Status**: ✅ Running

#### 🎬 Movies Service (GraphQL)
- **Port**: 8081
- **Context Path**: `/movies`
- **GraphQL Endpoint**: http://localhost:8081/movies/graphql
- **GraphiQL UI**: http://localhost:8081/movies/graphiql
- **Status**: ✅ Running with CORS
- **Allows**: GET, POST, PUT, DELETE, OPTIONS, PATCH

#### 👤 Preferences Service (GraphQL)
- **Port**: 8082
- **Context Path**: `/preferences`
- **GraphQL Endpoint**: http://localhost:8082/preferences/graphql
- **GraphiQL UI**: http://localhost:8082/preferences/graphiql
- **Status**: ✅ Running with CORS
- **Allows**: GET, POST, PUT, DELETE, OPTIONS, PATCH

#### 🔌 Gateway Service (GraphQL Federation)
- **Port**: 8083 (Changed from 8080)
- **Context Path**: `/api`
- **GraphQL Endpoint**: http://localhost:8083/api/graphql
- **GraphiQL UI**: http://localhost:8083/api/graphiql
- **Status**: ✅ Running with CORS
- **Note**: Optional unified API gateway (services work independently)

---

## CORS Configuration

All backend services are configured to accept CORS requests from:
- ✅ `http://localhost:3000` (React Frontend)
- ✅ `http://localhost:5173` (Vite Dev Server)
- ✅ `http://127.0.0.1:3000`
- ✅ `http://127.0.0.1:5173`

**Allowed Methods**: GET, POST, PUT, DELETE, PATCH, OPTIONS
**Allowed Headers**: All (`*`)
**Credentials**: Enabled
**Max Age**: 3600 seconds

---

## How to Use

### For Frontend Developers
The frontend can now call any backend service without CORS errors:

```javascript
// Movies Service
fetch('http://localhost:8081/movies/graphql', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ query: YOUR_QUERY })
})

// Preferences Service
fetch('http://localhost:8082/preferences/graphql', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ query: YOUR_MUTATION })
})
```

### Testing GraphQL APIs
1. Open GraphiQL UI for any service:
   - Movies: http://localhost:8081/movies/graphiql
   - Preferences: http://localhost:8082/preferences/graphiql
   - Gateway: http://localhost:8083/api/graphiql

2. Write queries/mutations and test directly in the browser

---

## Architecture

```
Frontend (React) - Port 3000
     ↓
     ├→ Movies Service (GraphQL) - Port 8081
     ├→ Preferences Service (GraphQL) - Port 8082
     └→ Gateway Service (Optional Federation) - Port 8083
```

---

## Troubleshooting

### CORS Issues Resolved ✅
- All services now include proper CORS headers
- Preflight requests (OPTIONS) are properly handled
- Credentials and custom headers are allowed

### Port Changes ✅
- Gateway moved from Port 8080 to Port 8083
- This avoids conflicts with other local services

### Frontend Configuration
Update your Apollo Client or GraphQL client endpoints to use:
- `http://localhost:8081/movies/graphql` (Movies)
- `http://localhost:8082/preferences/graphql` (Preferences)

---

## Restarting Services

```bash
# Movies Service
cd backend/movies-service
mvn spring-boot:run

# Preferences Service
cd backend/preferences-service
mvn spring-boot:run

# Gateway Service
cd backend/gateway
mvn spring-boot:run

# Frontend
cd frontend
npm start
```

Or use Docker Compose:
```bash
docker-compose up --build
```
