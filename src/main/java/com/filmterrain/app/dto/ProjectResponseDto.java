package com.filmterrain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponseDto {
    
    private Long id;
    private String projectName;
    private String description;
    private String type;
    private UserResponseDto user;
    private List<LocationResponseDto> favouriteFilmLocations;
    // private InfrastructureResponseDto infrastructure; need to define this DTO if needed
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}