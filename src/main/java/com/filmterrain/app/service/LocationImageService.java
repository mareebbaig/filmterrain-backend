package com.filmterrain.app.service;

import com.filmterrain.app.dto.ImageDto;
import com.filmterrain.app.dto.ImageResponseDto;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.model.LocationImage;
import com.filmterrain.app.repository.FilmingLocationRepository;
import com.filmterrain.app.repository.LocationImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class LocationImageService {

    private final LocationImageRepository locationImageRepository;

    public LocationImageService(LocationImageRepository locationImageRepository) {
        this.locationImageRepository = locationImageRepository;
    }

    @Transactional
    public List<LocationImage> saveImagesForLocation(FilmingLocation filmingLocation, List<ImageDto> images){
        ArrayList<LocationImage> locationImages = new ArrayList<>();
        for (ImageDto image : images){
            LocationImage locationImage = new LocationImage();
            locationImage.setFilmingLocation(filmingLocation);
            locationImage.setImageUrl(image.getImageUrl());

            locationImages.add(locationImage);
        }
        return locationImageRepository.saveAll(locationImages);
    }

    public ImageResponseDto toResponseDto(LocationImage locationImage){
        ImageResponseDto dto = new ImageResponseDto();
        dto.setImageId(locationImage.getId());
        dto.setImageUrl(locationImage.getImageUrl());

        return dto;
    }

}
