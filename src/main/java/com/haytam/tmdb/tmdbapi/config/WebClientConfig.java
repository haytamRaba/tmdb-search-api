package com.haytam.tmdb.tmdbapi.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Data
@Configuration
public class WebClientConfig {

    @Value("${tmdb.base.url}")
    private String tmdbBaseUrl;

    @Value("${tmdb.api.key}")
    private String tmdbApiKey;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(tmdbBaseUrl)
                .defaultHeader("Accept", "application/json")
                .defaultUriVariables(java.util.Map.of("api_key", tmdbApiKey))
                .build();
    }
}