package com.filmterrain.app.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmterrain.app.dto.ProjectDto;
import com.filmterrain.app.dto.ProjectResponseDto;
import com.filmterrain.app.dto.UserLocationsDto;
import com.filmterrain.app.service.ProjectService;
import com.filmterrain.app.service.JwtService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.PathVariable;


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
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                return ResponseEntity.status(401).build();
            }
            
            String token = authHeader.substring(7);
            
            Long userId = jwtService.extractUserId(token);
            
            if (userId == null) {
                return ResponseEntity.status(401).build();
            }
            
            List<ProjectResponseDto> projects = projectService.getProjectsByUserIdAsDto(userId);
            return ResponseEntity.ok(projects);
            
        } catch (Exception e) {
            System.err.println("Error getting user projects: " + e.getMessage());
            return ResponseEntity.status(500).build(); // Internal server error
        }
    }

    @PostMapping("/filming-locations")
    public ResponseEntity<?> addFilmingLocationToProject(
           @RequestBody UserLocationsDto userLocationsDto) {
        try {

            projectService.addFilmingLocationToProject(userLocationsDto);
            return ResponseEntity.ok("Filming location added to project successfully");
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error adding filming location to project: " + e.getMessage());
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    @DeleteMapping("/filming-locations")
    public ResponseEntity<?> removeFilmingLocationFromProject(
            @RequestBody UserLocationsDto userLocationsDto) {
        try {

            projectService.removeFilmingLocationFromProject(userLocationsDto);
            
            return ResponseEntity.ok().body("Filming location removed from project successfully");
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error removing filming location from project: " + e.getMessage());
            return ResponseEntity.status(500).body("Internal server error");
        }
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<?> updateProject(
            @PathVariable Long projectId,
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
            
            projectDto.setUserId(userId);
            
            // Update the project
            ProjectResponseDto updatedProject = projectService.updateProject(projectId, projectDto);
            
            return ResponseEntity.ok(updatedProject);
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error updating project: " + e.getMessage());
            return ResponseEntity.status(500).body("Internal server error");
        }
    }
}
