package com.movieapp.gateway.resolver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
public class GatewayResolver {

    @Value("${movies.service.url:http://localhost:8081}")
    private String moviesServiceUrl;

    @Value("${preferences.service.url:http://localhost:8082}")
    private String preferencesServiceUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @QueryMapping
    public List<Map<String, Object>> suggestedMovies(
            @Argument String genre,
            @Argument Double minRating,
            @Argument Integer maxYear,
            @Argument Integer limit) {
        String query = String.format("""
            query {
              suggestedMovies(genre: %s, minRating: %s, maxYear: %s, limit: %s) {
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
            """, 
            genre != null ? "\"" + genre + "\"" : "null",
            minRating != null ? minRating : "null",
            maxYear != null ? maxYear : "null",
            limit != null ? limit : "null"
        );

        return queryService(moviesServiceUrl + "/movies/graphql", query, "suggestedMovies");
    }

    @QueryMapping
    public Optional<Map<String, Object>> movie(@Argument String id) {
        String query = String.format("""
            query {
              movie(id: "%s") {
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
            """, id);

        List<Map<String, Object>> result = queryService(moviesServiceUrl + "/movies/graphql", query, "movie");
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @QueryMapping
    public Optional<Map<String, Object>> userPreferences(@Argument String userId) {
        String query = String.format("""
            query {
              userPreferences(userId: "%s") {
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
            """, userId);

        List<Map<String, Object>> result = queryService(preferencesServiceUrl + "/preferences/graphql", query, "userPreferences");
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @MutationMapping
    public Map<String, Object> rateMovie(
            @Argument String userId,
            @Argument String movieId,
            @Argument Double rating) {
        String query = String.format("""
            mutation {
              rateMovie(userId: "%s", movieId: "%s", rating: %s) {
                movieId
                rating
                ratedAt
              }
            }
            """, userId, movieId, rating);

        List<Map<String, Object>> result = queryService(preferencesServiceUrl + "/preferences/graphql", query, "rateMovie");
        return result.isEmpty() ? new HashMap<>() : result.get(0);
    }

    @MutationMapping
    public Optional<Map<String, Object>> addToWatchlist(
            @Argument String userId,
            @Argument String movieId) {
        String query = String.format("""
            mutation {
              addToWatchlist(userId: "%s", movieId: "%s") {
                userId
                watchedMovies
              }
            }
            """, userId, movieId);

        List<Map<String, Object>> result = queryService(preferencesServiceUrl + "/preferences/graphql", query, "addToWatchlist");
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    private List<Map<String, Object>> queryService(String endpoint, String query, String fieldName) {
        try {
            Map<String, String> request = new HashMap<>();
            request.put("query", query);

            String response = restTemplate.postForObject(endpoint, request, String.class);
            JsonNode jsonNode = objectMapper.readTree(response);

            if (jsonNode.has("data") && jsonNode.get("data").has(fieldName)) {
                JsonNode dataNode = jsonNode.get("data").get(fieldName);
                if (dataNode.isArray()) {
                    return objectMapper.convertValue(dataNode, List.class);
                } else if (dataNode.isObject()) {
                    return List.of(objectMapper.convertValue(dataNode, Map.class));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return List.of();
    }
}
