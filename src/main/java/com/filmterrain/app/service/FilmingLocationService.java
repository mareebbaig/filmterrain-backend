package com.filmterrain.app.service;

import com.filmterrain.app.dto.LocationResponseDto;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.model.LocationImage;
import com.filmterrain.app.repository.FilmingLocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FilmingLocationService {

    private final FilmingLocationRepository filmingLocationRepository;

    public FilmingLocationService(FilmingLocationRepository filmingLocationRepository) {
        this.filmingLocationRepository = filmingLocationRepository;
    }

    public List<FilmingLocation> getAllFilmingLocations(){
        return filmingLocationRepository.findAll();
    }

    public FilmingLocation getFilmingLocationById(Long id) {
        return filmingLocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filming location not found with id: " + id));
    }

    @Transactional
    public FilmingLocation saveFilmingLocation(FilmingLocation filmingLocation){
        return filmingLocationRepository.save(filmingLocation);
    }

    public LocationResponseDto toResponseDto(FilmingLocation filmingLocation){
        LocationResponseDto dto = toDto(filmingLocation);

        return dto;
    }

    public LocationResponseDto toResponseDto(FilmingLocation filmingLocation, List<LocationImage> images){
        LocationResponseDto dto = toDto(filmingLocation);

        if (images != null && !images.isEmpty()){
            dto.setImages(images.stream()
                    .map(LocationImage::getImageUrl)
                    .toList());
        }

        return dto;
    }

    private LocationResponseDto toDto(FilmingLocation filmingLocation){
        LocationResponseDto dto = new LocationResponseDto();

        dto.setId(filmingLocation.getId());
        dto.setLocationName(filmingLocation.getLocationName());
        dto.setAddress(filmingLocation.getAddress());
        dto.setLat(filmingLocation.getLat());
        dto.setLng(filmingLocation.getLng());
        dto.setLocationUrl(filmingLocation.getLocationUrl());
        dto.setConstructionYear(filmingLocation.getConstructionYear());
        dto.setAvailability(filmingLocation.getAvailability());
        dto.setPermitScore(filmingLocation.getPermitScore());
        dto.setUtilityConnection(filmingLocation.getUtilityConnection());
        dto.setSmoking(filmingLocation.getSmoking());
        dto.setAesthetics(filmingLocation.getAesthetics().getName());
        dto.setBuildingType(filmingLocation.getBuildingType().getName());

        return dto;
    }

}
