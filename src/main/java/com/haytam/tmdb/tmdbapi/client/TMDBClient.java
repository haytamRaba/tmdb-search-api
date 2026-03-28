package com.haytam.tmdb.tmdbapi.client;

import com.haytam.tmdb.tmdbapi.config.WebClientConfig;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class TMDBClient {

    private final WebClient webClient;
    private final WebClientConfig config;

    public TMDBClient(WebClient webClient, WebClientConfig config) {
        this.webClient = webClient;
        this.config = config;
    }

    public Mono<String> getMovies(int page, String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/movie")
                        .queryParam("api_key", config.getTmdbApiKey())
                        .queryParam("page", page)
                        .queryParam("query", query)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> getTvShows(int page, String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/tv")
                        .queryParam("api_key", config.getTmdbApiKey())
                        .queryParam("page", page)
                        .queryParam("query", query)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }

    public Mono<String> getPersons(int page, String query) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search/person")
                        .queryParam("api_key", config.getTmdbApiKey())
                        .queryParam("page", page)
                        .queryParam("query", query)
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }
}