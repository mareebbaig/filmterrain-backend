package com.filmterrain.app.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {

    private Long id;
    private String username;
    private String email;
    private String token;
    private long expiresIn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}