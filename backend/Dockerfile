# Build stage for movies-service
FROM maven:3.9-eclipse-temurin-17 as builder-movies
WORKDIR /workspace/movies
COPY backend/movies-service/pom.xml .
COPY backend/pom.xml ../
RUN mvn dependency:go-offline
COPY backend/movies-service/src ./src
RUN mvn clean package -DskipTests

# Build stage for preferences-service
FROM maven:3.9-eclipse-temurin-17 as builder-preferences
WORKDIR /workspace/preferences
COPY backend/preferences-service/pom.xml .
COPY backend/pom.xml ../
RUN mvn dependency:go-offline
COPY backend/preferences-service/src ./src
RUN mvn clean package -DskipTests

# Build stage for gateway
FROM maven:3.9-eclipse-temurin-17 as builder-gateway
WORKDIR /workspace/gateway
COPY backend/gateway/pom.xml .
COPY backend/pom.xml ../
RUN mvn dependency:go-offline
COPY backend/gateway/src ./src
RUN mvn clean package -DskipTests

# Runtime stage for movies-service
FROM eclipse-temurin:17-jre-focal as movies-service
WORKDIR /app
COPY --from=builder-movies /workspace/movies/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]

# Runtime stage for preferences-service
FROM eclipse-temurin:17-jre-focal as preferences-service
WORKDIR /app
COPY --from=builder-preferences /workspace/preferences/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]

# Runtime stage for gateway
FROM eclipse-temurin:17-jre-focal as gateway
WORKDIR /app
COPY --from=builder-gateway /workspace/gateway/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
