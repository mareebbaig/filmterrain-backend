package com.filmterrain.app.controller;

import com.filmterrain.app.dto.FilmingLocationDto;
import com.filmterrain.app.dto.LocationResponseDto;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.service.FilmingLocationService;
import com.filmterrain.app.service.LocationFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/filming-locations")
public class FilmingLocationController {

    private final LocationFacade locationFacade;
    private final FilmingLocationService filmingLocationService;

    public FilmingLocationController(LocationFacade locationFacade, FilmingLocationService filmingLocationService) {
        this.locationFacade = locationFacade;
        this.filmingLocationService = filmingLocationService;
    }

    @GetMapping
    public ResponseEntity<List<LocationResponseDto>> getAllFilmingLocations(){
        return ResponseEntity.ok(locationFacade.getAllFilmingLocations());
    }

    @PostMapping
    public ResponseEntity<LocationResponseDto> postFilmingLocation(@RequestBody FilmingLocationDto filmingLocationDto){
        LocationResponseDto filmingLocation = locationFacade.saveFilmingLocationWithImages(filmingLocationDto);
        return ResponseEntity.ok(filmingLocation);
    }

}
