package com.filmterrain.app.service;

import com.filmterrain.app.dto.FilmingHistoryDto;
import com.filmterrain.app.dto.FilmingHistoryResponseDto;
import com.filmterrain.app.exception.ResourceNotFoundException;
import com.filmterrain.app.model.FilmingHistory;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.repository.FilmingHistoryRepository;
import com.filmterrain.app.repository.FilmingLocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmingHistoryService {

    private final FilmingHistoryRepository filmingHistoryRepository;
    private final FilmingLocationRepository filmingLocationRepository;


    public FilmingHistoryService(FilmingHistoryRepository filmingHistoryRepository, FilmingLocationRepository filmingLocationRepository) {
        this.filmingHistoryRepository = filmingHistoryRepository;
        this.filmingLocationRepository = filmingLocationRepository;
    }

    public List<FilmingHistoryResponseDto> getHistoryByLocationId(Long id){
        List<FilmingHistory> filmingHistories = filmingHistoryRepository.findByFilmingLocationId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filming location does not exist with id: " + id));

        return filmingHistories.stream()
                .map(this::toResponseDto)
                .toList();
    }

    public FilmingHistoryResponseDto createFilmingHistory(Long id, FilmingHistoryDto filmingHistoryDto){

        FilmingHistory filmingHistory = new FilmingHistory();
        FilmingLocation filmingLocation = filmingLocationRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Location with provided id not found: " + id));

        filmingHistory.setMovieName(filmingHistoryDto.getMovieName());
        filmingHistory.setDirector(filmingHistoryDto.getDirector());
        filmingHistory.setFilmingDate(filmingHistoryDto.getFilmingDate());
        filmingHistory.setFilmingLocation(filmingLocation);

        return toResponseDto(filmingHistoryRepository.save(filmingHistory));
    }

    public FilmingHistoryResponseDto toResponseDto(FilmingHistory filmingHistory){
        FilmingHistoryResponseDto dto = new FilmingHistoryResponseDto();

        dto.setId(filmingHistory.getId());
        dto.setMovieName(filmingHistory.getMovieName());
        dto.setDirector(filmingHistory.getDirector());
        dto.setFilmingDate(filmingHistory.getFilmingDate());

        return dto;
    }

}
