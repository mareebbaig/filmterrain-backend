package com.filmterrain.app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.filmterrain.app.dto.UserRatingsDto;
import com.filmterrain.app.service.JwtService;
import com.filmterrain.app.service.UserRatingsService;
import com.filmterrain.app.util.ErrorResponseUtil;
import com.filmterrain.app.util.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/v1/ratings")
public class UserRatingsController {

    private final UserRatingsService userRatingService;
    private final JwtService jwtService;

    UserRatingsController(UserRatingsService userRatingService, JwtService jwtService) {
        this.userRatingService = userRatingService;
        this.jwtService = jwtService;
    }

    @PostMapping("")
    public ResponseEntity<?> saveUserRating(@RequestBody UserRatingsDto userRatingDto,
            @RequestHeader("Authorization") String authorizationHeader) {

        try {
            if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(401).build();
            }

            String token = authorizationHeader.substring(7);

            Long userId = jwtService.extractUserId(token);

            if (userId == null) {
                return ResponseEntity.status(401).build();
            }

            UserRatingsDto savedRating = userRatingService.saveUserRating(userRatingDto, userId);

            return ResponseEntity.ok(savedRating);
        } catch (RuntimeException e) {
            return ErrorResponseUtil.handleNotFoundException(e.getMessage());
            // return ResponseEntity.status(404).body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }

    }
}
