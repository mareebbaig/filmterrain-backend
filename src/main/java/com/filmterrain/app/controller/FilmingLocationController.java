package com.filmterrain.app.controller;

import com.filmterrain.app.dto.FilmingHistoryDto;
import com.filmterrain.app.dto.FilmingHistoryResponseDto;
import com.filmterrain.app.dto.FilmingLocationDto;
import com.filmterrain.app.dto.LocationResponseDto;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.service.FilmingHistoryService;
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
    private final FilmingHistoryService filmingHistoryService;

    public FilmingLocationController(LocationFacade locationFacade, FilmingLocationService filmingLocationService, FilmingHistoryService filmingHistoryService) {
        this.locationFacade = locationFacade;
        this.filmingLocationService = filmingLocationService;
        this.filmingHistoryService = filmingHistoryService;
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

    @GetMapping("/{locationId}/histories")
    public ResponseEntity<List<FilmingHistoryResponseDto>> getFilmingHistory(@PathVariable Long locationId){
        return ResponseEntity.ok(filmingHistoryService.getHistoryByLocationId(locationId));
    }

    @PostMapping("/{locationId}/histories")
    public ResponseEntity<FilmingHistoryResponseDto> postLocationHistory(@PathVariable Long locationId, @RequestBody FilmingHistoryDto filmingHistoryDto){
        FilmingHistoryResponseDto response = filmingHistoryService.createFilmingHistory(locationId, filmingHistoryDto);

        return ResponseEntity.ok(response);
    }

}
