package com.haytam.tmdb.tmdbapi.util;

import com.haytam.tmdb.tmdbapi.dto.MovieDto;
import com.haytam.tmdb.tmdbapi.dto.PaginationDto;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class MapperUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static PaginationDto<MovieDto> mapMovieJsonToPaginationDto(String json) {
        try {
            JsonNode root = mapper.readTree(json);
            List<MovieDto> movies = StreamSupport.stream(root.get("results").spliterator(), false)
                    .map(node -> MovieDto.builder()
                            .id(node.get("id").asLong())
                            .title(node.get("title").asText())
                            .overview(node.get("overview").asText())
                            .releaseDate(node.get("release_date").asText())
                            .voteAverage(node.get("vote_average").asDouble())
                            .posterPath(node.get("poster_path").asText())
                            .build())
                    .collect(Collectors.toList());

            return PaginationDto.<MovieDto>builder()
                    .page(root.get("page").asInt())
                    .totalPages(root.get("total_pages").asInt())
                    .totalResults(root.get("total_results").asLong())
                    .results(movies)
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error mapping TMDB response", e);
        }
    }
}