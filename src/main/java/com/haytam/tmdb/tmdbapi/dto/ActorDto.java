package com.haytam.tmdb.tmdbapi.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActorDto {
    private Long id;

    @NotBlank
    private String name;

    private String profilePath;

    private String knownFor;
}