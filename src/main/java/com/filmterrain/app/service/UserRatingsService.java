package com.filmterrain.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.filmterrain.app.dto.UserRatingsDto;
import com.filmterrain.app.model.UserRatings;
import com.filmterrain.app.repository.UserRatingRepository;
import com.filmterrain.app.service.FilmingLocationService;
import com.filmterrain.app.service.ProjectService;
import com.filmterrain.app.service.UserService;

@Service
public class UserRatingsService {

    private final UserRatingRepository userRatingRepository;
    private final FilmingLocationService filmingLocationService;
    private final ProjectService projectService;
    private final UserService userService;

    public UserRatingsService(UserRatingRepository userRatingRepository, FilmingLocationService filmingLocationService,
            ProjectService projectService, UserService userService) {
        this.userRatingRepository = userRatingRepository;
        this.filmingLocationService = filmingLocationService;
        this.projectService = projectService;
        this.userService = userService;
    }

    @Transactional
    public UserRatingsDto saveUserRating(UserRatingsDto userRatingsDto, Long userId) {

        try{
            UserRatings userRating = new UserRatings();
            userRating.setFilmingLocation(filmingLocationService.getFilmingLocationById(userRatingsDto.getLocationId()));
            userRating.setProject(projectService.getProjectById(userRatingsDto.getProjectId()));
            userRating.setUser(userService.getUserById(userId));
            userRating.setRating(userRatingsDto.getRating());
            
            UserRatings savedUserRating = userRatingRepository.save(userRating);
            
            return toDto(savedUserRating);
        }
        catch (Exception e) {
            System.err.println("Error saving user rating: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    public Double getAverageRatingForLocation(Long locationId) {
        return userRatingRepository.getAverageRatingForLocation(locationId);
    }

    private UserRatingsDto toDto(UserRatings userRatings) {
        if (userRatings == null) {
            return null;
        }

        UserRatingsDto dto = new UserRatingsDto();
        dto.setLocationId(userRatings.getFilmingLocation().getId());
        dto.setProjectId(userRatings.getProject().getId());
        dto.setRating(userRatings.getRating());

        return dto;
    }
}
