package com.filmterrain.app.dto;


import com.filmterrain.app.model.FilmingLocation;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FilmingHistoryDto {

    private String movieName;
    private String director;
    private LocalDateTime filmingDate;

}
