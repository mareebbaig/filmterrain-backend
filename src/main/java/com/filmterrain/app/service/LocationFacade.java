package com.filmterrain.app.service;

import com.filmterrain.app.dto.FilmingLocationDto;
import com.filmterrain.app.dto.ImageResponseDto;
import com.filmterrain.app.dto.LocationResponseDto;
import com.filmterrain.app.model.Aesthetics;
import com.filmterrain.app.model.BuildingType;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.model.LocationImage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationFacade {

    private final FilmingLocationService filmingLocationService;
    private final AestheticsService aestheticsService;
    private final BuildingTypeService buildingTypeService;
    private final LocationImageService locationImageService;
    private final UserRatingsService userRatingsService;

    public LocationFacade(FilmingLocationService filmingLocationService, AestheticsService aestheticsService, 
                         BuildingTypeService buildingTypeService, LocationImageService locationImageService,
                         UserRatingsService userRatingsService) {
        this.filmingLocationService = filmingLocationService;
        this.aestheticsService = aestheticsService;
        this.buildingTypeService = buildingTypeService;
        this.locationImageService = locationImageService;
        this.userRatingsService = userRatingsService;
    }

    public List<LocationResponseDto> getAllFilmingLocations(){
        List<FilmingLocation> filmingLocations = filmingLocationService.getAllFilmingLocations();
        ArrayList<LocationResponseDto> locationResponseDtoArrayList = new ArrayList<>();

        for(FilmingLocation filmingLocation : filmingLocations){
            LocationResponseDto locationResponseDto = filmingLocationService.toResponseDto(filmingLocation);
            List<String> responseImages = getImagesResponseDto(filmingLocation.getLocationImages());
            locationResponseDto.setImages(responseImages);
            
            // Add average rating
            Double averageRating = userRatingsService.getAverageRatingForLocation(filmingLocation.getId());
            locationResponseDto.setRating(averageRating != null ? averageRating : 0.0);
            
            locationResponseDtoArrayList.add(locationResponseDto);
        }

        return locationResponseDtoArrayList;
    }

    @Transactional
    public LocationResponseDto saveFilmingLocationWithImages(FilmingLocationDto filmingLocationDto){
        Aesthetics aesthetics = aestheticsService.getAestheticsByName(filmingLocationDto.getAesthetics());
        BuildingType buildingType = buildingTypeService.getBuildingTypeByName(filmingLocationDto.getBuildingType());

        FilmingLocation filmingLocation = getFilmingLocation(filmingLocationDto, aesthetics, buildingType);

        FilmingLocation savedLocation = filmingLocationService.saveFilmingLocation(filmingLocation);

        List<LocationImage> locationImages =  locationImageService.saveImagesForLocation(savedLocation, filmingLocationDto.getImageDtoList());
        List<String> responseImages = getImagesResponseDto(locationImages);

        LocationResponseDto dto = filmingLocationService.toResponseDto(savedLocation);
        dto.setImages(responseImages);

        return dto;
    }

    private static FilmingLocation getFilmingLocation(FilmingLocationDto filmingLocationDto, Aesthetics aesthetics, BuildingType buildingType) {
        FilmingLocation filmingLocation = new FilmingLocation();
        filmingLocation.setLocationName(filmingLocationDto.getLocationName());
        filmingLocation.setAddress(filmingLocationDto.getAddress());
        filmingLocation.setLat(filmingLocationDto.getLat());
        filmingLocation.setLng(filmingLocationDto.getLng());
        filmingLocation.setLocationUrl(filmingLocationDto.getLocationUrl());
        filmingLocation.setConstructionYear(filmingLocationDto.getConstructionYear());
        filmingLocation.setAvailability(filmingLocationDto.getAvailability());
        filmingLocation.setPermitScore(filmingLocationDto.getPermitScore());
        filmingLocation.setUtilityConnection(filmingLocationDto.getUtilityConnection());
        filmingLocation.setSmoking(filmingLocationDto.getSmoking());
        filmingLocation.setAesthetics(aesthetics);
        filmingLocation.setBuildingType(buildingType);
        return filmingLocation;
    }

    private List<String> getImagesResponseDto(List<LocationImage> locationImages){
        return locationImages.stream()
                .map(LocationImage::getImageUrl)
                .toList();
    }

}
