package com.haytam.tmdb.tmdbapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TvShowDto {
    private Long id;

    @NotBlank
    private String name;

    private String overview;

    private String firstAirDate;

    private Double voteAverage;

    private List<String> genres;

    private String posterPath;
}