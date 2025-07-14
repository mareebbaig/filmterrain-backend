package com.filmterrain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FilmingHistoryResponseDto {

    private Long id;
    private String movieName;
    private String director;
    private LocalDateTime filmingDate;

}
