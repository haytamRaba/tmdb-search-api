package com.haytam.tmdb.tmdbapi.service;



import com.haytam.tmdb.tmdbapi.client.TMDBClient;
import com.haytam.tmdb.tmdbapi.dto.MovieDto;
import com.haytam.tmdb.tmdbapi.dto.PaginationDto;
import com.haytam.tmdb.tmdbapi.util.MapperUtil;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class TMDBService {

    private final TMDBClient client;

    public TMDBService(TMDBClient client) {
        this.client = client;
    }

    public Mono<PaginationDto<MovieDto>> searchMovies(String query, int page) {
        return client.getMovies(page, query)
                .map(MapperUtil::mapMovieJsonToPaginationDto);
    }
}
