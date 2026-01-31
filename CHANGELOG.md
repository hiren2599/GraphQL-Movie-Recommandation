# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2026-01-31

### Added

**Backend Services:**
- Movies Service with GraphQL API for movie catalog and suggestions
  - Query movies by genre, rating, release year
  - Search and filter capabilities
  - H2 in-memory database
  
- Preferences Service with user management
  - User preferences and favorite genres
  - Movie rating system
  - Watchlist management
  - Rate and review movies

- GraphQL Gateway (Apollo Federation)
  - Unified API endpoint for all services
  - Service federation and composition
  - Batch query optimization

**Frontend:**
- React 18 application with Apollo Client
  - Movie discovery interface
  - Search and filtering
  - User preference management
  - Watchlist UI
  - Rating and review functionality

**Infrastructure:**
- Docker and Docker Compose support
- CORS configuration for all services
- Spring WebFlux reactive stack
- GraphQL schema first architecture
- In-memory H2 databases with auto-initialization

**Documentation:**
- Comprehensive README with architecture diagrams
- API documentation with GraphQL examples
- Setup and installation guide
- Troubleshooting guide
- Use cases and testing scenarios
- Contributing guidelines

### Features

- ✅ Movie Search by Genre, Rating, Release Year
- ✅ User Preferences Management
- ✅ Movie Rating System
- ✅ Watchlist Management
- ✅ GraphQL API with Apollo Federation
- ✅ React Frontend with Apollo Client
- ✅ CORS-enabled for seamless frontend-backend communication
- ✅ Docker and Docker Compose support
- ✅ H2 In-Memory Database
- ✅ Reactive Spring Boot with WebFlux

### Technical Details

- **Languages:** Java 17, JavaScript (ES6+)
- **Frameworks:** Spring Boot 3.2.0, React 18, Apollo Client 3.8
- **Build Tools:** Maven 3.9.12, npm 11.6.2
- **Databases:** H2 (in-memory)
- **API:** GraphQL with Spring GraphQL
- **Architecture:** Microservices with GraphQL Federation

---

## Planned Features (Future Releases)

- [ ] PostgreSQL integration for production
- [ ] User authentication and authorization
- [ ] Movie recommendations engine
- [ ] Social features (follow users, reviews)
- [ ] Advanced analytics and reporting
- [ ] Caching layer (Redis)
- [ ] Event streaming (Kafka)
- [ ] Mobile app (React Native)
- [ ] Kubernetes deployment manifests
- [ ] CI/CD Pipeline (GitHub Actions)

---

## Version History

### [0.9.0] - Beta Release (Pre-release)
- Initial implementation of core features
- GraphQL schema design
- Frontend React components

---

## How to Report Issues

Found a bug? Please report it on the [Issues page](https://github.com/yourusername/movie-suggestion-app/issues).

## Security

For security vulnerabilities, please email security@example.com instead of using the issue tracker.

## Contributors

See [Contributors](https://github.com/yourusername/movie-suggestion-app/graphs/contributors)
