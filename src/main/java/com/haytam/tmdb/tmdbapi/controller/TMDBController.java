package com.haytam.tmdb.tmdbapi.controller;

import com.haytam.tmdb.tmdbapi.dto.MovieDto;
import com.haytam.tmdb.tmdbapi.dto.PaginationDto;
import com.haytam.tmdb.tmdbapi.service.TMDBService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class TMDBController {

    private final TMDBService service;

    public TMDBController(TMDBService service) {
        this.service = service;
    }

    @GetMapping("/movies")
    public Mono<PaginationDto<MovieDto>> getMovies(
            @RequestParam String query,
            @RequestParam(defaultValue = "1") int page
    ) {
        return service.searchMovies(query, page);
    }
}