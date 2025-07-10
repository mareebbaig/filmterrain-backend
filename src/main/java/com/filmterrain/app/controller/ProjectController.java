package com.filmterrain.app.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmterrain.app.dto.ProjectDto;
import com.filmterrain.app.dto.ProjectResponseDto;
import com.filmterrain.app.service.ProjectService;
import com.filmterrain.app.service.JwtService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;


@RestController
@RequestMapping("/v1/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final JwtService jwtService;

    public ProjectController(ProjectService projectService, JwtService jwtService) {
        this.projectService = projectService;
        this.jwtService = jwtService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<ProjectResponseDto>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjectsAsDto());
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDto> createProject(
            @RequestBody ProjectDto projectDto,
            @RequestHeader("Authorization") String authHeader) {
        
        try {
            // Extract JWT token from Authorization header
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(401).build(); // Unauthorized
            }
            
            String token = authHeader.substring(7); // Remove "Bearer " prefix
            
            // Extract user ID from JWT token
            Long userId = jwtService.extractUserId(token);
            
            if (userId == null) {
                return ResponseEntity.status(401).build(); // Unauthorized
            }
            
            // Set the user ID in the DTO (this ensures the project is created for the authenticated user)
            projectDto.setUserId(userId);
            
            ProjectResponseDto createdProject = projectService.createProject(projectDto);
            return ResponseEntity.ok(createdProject);
            
        } catch (Exception e) {
            // Log the error for debugging
            System.err.println("Error creating project: " + e.getMessage());
            return ResponseEntity.status(500).build(); // Internal server error
        }
    }

    @GetMapping("/my-projects")
    public ResponseEntity<List<ProjectResponseDto>> getMyProjects(
            @RequestHeader("Authorization") String authHeader) {
        
        try {
            // Extract JWT token from Authorization header
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(401).build(); // Unauthorized
            }
            
            String token = authHeader.substring(7); // Remove "Bearer " prefix
            
            // Extract user ID from JWT token
            Long userId = jwtService.extractUserId(token);
            
            if (userId == null) {
                return ResponseEntity.status(401).build(); // Unauthorized
            }
            
            // Get projects for the authenticated user
            List<ProjectResponseDto> projects = projectService.getProjectsByUserIdAsDto(userId);
            return ResponseEntity.ok(projects);
            
        } catch (Exception e) {
            // Log the error for debugging
            System.err.println("Error getting user projects: " + e.getMessage());
            return ResponseEntity.status(500).build(); // Internal server error
        }
    }
}
