package com.movieapp.movies.config;

import com.movieapp.movies.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired
    private MovieService movieService;

    @Bean
    public CommandLineRunner initializeData() {
        return args -> {
            try {
                Thread.sleep(2000); // Wait for Hibernate to create tables
                movieService.initializeSampleData();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
    }
}

