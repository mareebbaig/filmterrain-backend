package com.filmterrain.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.filmterrain.app.model.Project;
import com.filmterrain.app.model.User;
import com.filmterrain.app.repository.ProjectRepository;
import com.filmterrain.app.dto.LocationResponseDto;
import com.filmterrain.app.dto.ProjectDto;
import com.filmterrain.app.dto.ProjectResponseDto;
import com.filmterrain.app.dto.UserLocationsDto;
import com.filmterrain.app.dto.UserResponseDto;
import com.filmterrain.app.repository.FilmingLocationRepository;
import com.filmterrain.app.model.FilmingLocation;

@Service
public class ProjectService {

    private final UserService userService;
    private final ProjectRepository projectRepository;
    private final FilmingLocationService filmingLocationService;

    @Autowired
    private FilmingLocationRepository filmingLocationRepository;

    public ProjectService(ProjectRepository projectRepository, UserService userService, FilmingLocationService filmingLocationService) {
        this.userService = userService;
        this.projectRepository = projectRepository;
        this.filmingLocationService = filmingLocationService;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public ProjectResponseDto toResponseDto(Project project) {
        if (project == null) {
            return null;
        }

        ProjectResponseDto responseDto = new ProjectResponseDto();
        responseDto.setId(project.getId());
        responseDto.setProjectName(project.getProjectName());
        responseDto.setDescription(project.getDescription());
        responseDto.setCreatedAt(project.getCreatedAt());
        responseDto.setUpdatedAt(project.getUpdatedAt());
        responseDto.setType(project.getType());

        // Convert User entity to UserResponseDto
        if (project.getUser() != null) {
            UserResponseDto userDto = new UserResponseDto();
            userDto.setId(project.getUser().getId());
            userDto.setUsername(project.getUser().getUsername());
            userDto.setEmail(project.getUser().getEmail());
            userDto.setCreatedAt(project.getUser().getCreatedAt());
            userDto.setUpdatedAt(project.getUser().getUpdatedAt());

            responseDto.setUser(userDto);
        }

        if (project.getFilmingLocations() != null && !project.getFilmingLocations().isEmpty()) {
            List<LocationResponseDto> locationDtos = project.getFilmingLocations().stream()
                    .map(loc -> filmingLocationService.toResponseDto(loc, loc.getLocationImages()))
                    .collect(Collectors.toList());
            responseDto.setFavouriteFilmLocations(locationDtos);
        }

        return responseDto;
    }

    public List<ProjectResponseDto> toResponseDtoList(List<Project> projects) {
        if (projects == null || projects.isEmpty()) {
            return List.of();
        }

        return projects.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<ProjectResponseDto> getAllProjectsAsDto() {
        List<Project> projects = projectRepository.findAll();
        return toResponseDtoList(projects);
    }

    public List<Project> getProjectsByUserId(Long userId) {
        return projectRepository.findByUserId(userId);
    }

    public Project getProjectById(Long projectId) {
        return projectRepository.findById(projectId).orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
    }

    public List<ProjectResponseDto> getProjectsByUserIdAsDto(Long userId) {
        List<Project> projects = getProjectsByUserId(userId);
        return toResponseDtoList(projects);
    }

    @Transactional
    public ProjectResponseDto createProject(ProjectDto projectDto) {
        if (projectDto == null) {
            throw new IllegalArgumentException("ProjectDto cannot be null");
        }

        Project project = getProject(projectDto);
        System.out.println("Creating project: " + project.getType());

        return toResponseDto(projectRepository.save(project));
    }

    private Project getProject(ProjectDto projectDto) {
        try {
            Project project = new Project();
            User user = userService.getUserById(projectDto.getUserId());

        project.setProjectName(projectDto.getProjectName());
        project.setDescription(projectDto.getDescription());
        project.setUser(user);
        project.setType(projectDto.getType());
        return project;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create project: " + e.getMessage(), e);
        }
    }

    public void addFilmingLocationToProject(UserLocationsDto UserLocationsDto) {
        Project project = projectRepository.findById(UserLocationsDto.getProjectID())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        FilmingLocation filmingLocation = filmingLocationRepository.findById(UserLocationsDto.getFilimingLocationID())
                .orElseThrow(() -> new RuntimeException("Filming location not found"));

        project.getFilmingLocations().add(filmingLocation);
        projectRepository.save(project);
    }

    @Transactional
    public void removeFilmingLocationFromProject(UserLocationsDto userLocationsDto) {
        Project project = projectRepository.findById(userLocationsDto.getProjectID())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        FilmingLocation filmingLocation = filmingLocationRepository.findById(userLocationsDto.getFilimingLocationID())
                .orElseThrow(() -> new RuntimeException("Filming location not found"));

        boolean removed = project.getFilmingLocations().remove(filmingLocation);

        if (!removed) {
            throw new RuntimeException("Filming location is not associated with this project");
        }

        projectRepository.save(project);
    }

    @Transactional
    public ProjectResponseDto updateProject(Long projectId, ProjectDto projectDto) {
        if (projectDto == null) {
            throw new IllegalArgumentException("Project cannot be null");
        }
        
        // Find the existing project
        Project existingProject = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        // Verify that the project belongs to the authenticated user
        if (!existingProject.getUser().getId().equals(projectDto.getUserId())) {
            throw new RuntimeException("You are not authorized to update this project");
        }
        
        // Update the project fields
        if (projectDto.getProjectName() != null && !projectDto.getProjectName().trim().isEmpty()) {
            existingProject.setProjectName(projectDto.getProjectName());
        }
        
        if (projectDto.getDescription() != null && !projectDto.getDescription().trim().isEmpty()) {
            existingProject.setDescription(projectDto.getDescription());
        }
        
        if (projectDto.getType() != null && !projectDto.getType().trim().isEmpty()) {
            existingProject.setType(projectDto.getType());
        }
        
        // Save the updated project
        Project updatedProject = projectRepository.save(existingProject);
        
        return toResponseDto(updatedProject);
    }
}
