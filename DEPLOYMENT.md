# Deployment Guide

## Local Development

### Prerequisites
- Java 17+
- Node.js 18+
- Maven 3.9+

### Quick Start

#### Windows
```bash
./setup.bat
```

#### Linux/Mac
```bash
chmod +x setup.sh
./setup.sh
```

### Manual Setup

#### 1. Build Backend
```bash
cd backend
mvn clean install -DskipTests
```

#### 2. Start Services (in separate terminals)

Movies Service:
```bash
cd backend/movies-service
mvn spring-boot:run
```

Preferences Service:
```bash
cd backend/preferences-service
mvn spring-boot:run
```

Gateway:
```bash
cd backend/gateway
mvn spring-boot:run
```

#### 3. Start Frontend
```bash
cd frontend
npm install
npm start
```

#### 4. Access Application
- Frontend: http://localhost:3000
- GraphiQL: http://localhost:8080/api/graphiql

---

## Docker Deployment

### Quick Start with Docker Compose

```bash
docker-compose up --build
```

Services will be available at:
- Frontend: http://localhost:3000
- Gateway: http://localhost:8080/api/graphql
- Movies Service: http://localhost:8081/movies/graphql
- Preferences Service: http://localhost:8082/preferences/graphql

### Stop Services
```bash
docker-compose down
```

### Stop and Remove Volumes
```bash
docker-compose down -v
```

---

## Production Deployment

### AWS ECS Deployment

1. **Build Docker Images:**
   ```bash
   docker build -f backend/Dockerfile --target gateway -t movie-gateway:latest .
   docker build -f backend/Dockerfile --target movies-service -t movie-movies-service:latest .
   docker build -f backend/Dockerfile --target preferences-service -t movie-preferences-service:latest .
   docker build -f frontend/Dockerfile -t movie-frontend:latest ./frontend
   ```

2. **Push to ECR:**
   ```bash
   aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin YOUR_ECR_REGISTRY
   docker tag movie-gateway:latest YOUR_ECR_REGISTRY/movie-gateway:latest
   docker push YOUR_ECR_REGISTRY/movie-gateway:latest
   # Repeat for other services
   ```

3. **Deploy ECS Tasks:**
   - Create task definitions for each service
   - Create ECS services with load balancer
   - Configure auto-scaling

### Kubernetes Deployment

1. **Create Deployment Manifests:**
   - Create gateway-deployment.yaml
   - Create movies-service-deployment.yaml
   - Create preferences-service-deployment.yaml
   - Create frontend-deployment.yaml

2. **Deploy:**
   ```bash
   kubectl apply -f backend/k8s/
   kubectl apply -f frontend/k8s/
   ```

3. **Verify Deployment:**
   ```bash
   kubectl get pods
   kubectl get svc
   ```

### Production Database Setup

Replace H2 with PostgreSQL:

1. **Update Backend POM:**
   ```xml
   <dependency>
       <groupId>org.postgresql</groupId>
       <artifactId>postgresql</artifactId>
       <version>42.6.0</version>
   </dependency>
   ```

2. **Update application.yml:**
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://db-host:5432/moviedb
       username: ${DB_USERNAME}
       password: ${DB_PASSWORD}
       driver-class-name: org.postgresql.Driver
     jpa:
       database-platform: org.hibernate.dialect.PostgreSQL10Dialect
       hibernate:
         ddl-auto: validate
   ```

### CDN Setup

1. **Build Frontend for Production:**
   ```bash
   cd frontend
   npm run build
   ```

2. **Upload to S3:**
   ```bash
   aws s3 sync build/ s3://your-bucket-name/
   ```

3. **Configure CloudFront:**
   - Create CloudFront distribution
   - Point to S3 bucket
   - Set cache policies

### HTTPS/SSL Configuration

1. **Generate SSL Certificate (Let's Encrypt):**
   ```bash
   certbot certonly --standalone -d yourdomain.com
   ```

2. **Configure in Docker Compose:**
   ```yaml
   frontend:
     ports:
       - "443:443"
     volumes:
       - /etc/letsencrypt:/etc/letsencrypt:ro
   ```

---

## Monitoring

### Application Monitoring

Enable Spring Boot Actuator metrics:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,metrics,prometheus
```

### Logging

View logs from services:

```bash
# Docker Compose
docker-compose logs -f gateway
docker-compose logs -f movies-service
docker-compose logs -f preferences-service

# Local
tail -f backend/gateway/logs/app.log
```

### Performance Monitoring

1. **Database Monitoring:**
   - Monitor H2 console or PostgreSQL metrics
   - Set up slow query logging

2. **API Monitoring:**
   - Use Datadog or New Relic for APM
   - Monitor GraphQL query performance

---

## Scaling

### Horizontal Scaling

1. **Load Balancer Setup:**
   - Configure Nginx or HAProxy
   - Route traffic to multiple gateway instances

2. **Service Replication:**
   ```bash
   docker-compose up --scale gateway=3 --scale movies-service=2
   ```

### Caching Strategy

1. **Redis Cache:**
   - Cache popular movie searches
   - Cache user preferences

2. **Apollo Client Cache:**
   - Configure cache policies in client
   - Set appropriate TTLs

---

## Troubleshooting

### Services Not Starting

1. Check ports are available:
   ```bash
   netstat -an | grep 8080
   netstat -an | grep 8081
   netstat -an | grep 8082
   ```

2. Check logs:
   ```bash
   docker-compose logs gateway
   ```

### GraphQL Errors

1. Verify schema is valid:
   ```bash
   curl http://localhost:8080/api/graphql
   ```

2. Check federation configuration

### Database Issues

1. Verify connection string
2. Check database permissions
3. Run migrations if using Flyway

### Frontend Not Loading

1. Check API endpoint in apolloClient.js
2. Verify CORS is enabled
3. Check browser console for errors

---

## Backup & Recovery

### Database Backup

```bash
# PostgreSQL
pg_dump -U username moviedb > backup.sql

# H2
# Data is in-memory, no backup needed for demo
```

### Environment Variables

Store sensitive data in .env files (not in git):
```
DB_USERNAME=admin
DB_PASSWORD=secure_password
API_KEY=your_api_key
```

---

## Maintenance

### Dependency Updates

```bash
# Backend
cd backend
mvn versions:display-dependency-updates

# Frontend
cd frontend
npm outdated
npm update
```

### Regular Tasks

- Monitor disk space
- Review logs for errors
- Update SSL certificates
- Test disaster recovery procedures

---

## Support

For deployment issues, refer to:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://react.dev)
- [Apollo Client Documentation](https://www.apollographql.com/docs/react)
- [Docker Documentation](https://docs.docker.com)
