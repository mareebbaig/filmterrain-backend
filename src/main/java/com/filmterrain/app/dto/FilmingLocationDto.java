package com.filmterrain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FilmingLocationDto {

    private String locationName;
    private String address;
    private Double lat;
    private Double lng;
    private String locationUrl;
    private Integer constructionYear;
    private String availability;
    private Integer permitScore;
    private String utilityConnection;
    private Boolean smoking;
    private String aesthetics;
    private String buildingType;
    private List<TagDto> tagDtoList;
    private List<ImageDto> imageDtoList;

}
