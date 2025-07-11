package com.filmterrain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InfrastructureResponseDto {

    private Long id;
    private String locationName;
    private String address;
    private Double lat;
    private Double lng;
    private String locationUrl;
    private String locationType;

}
