package com.filmterrain.app.service;

import java.security.PublicKey;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.filmterrain.app.model.Aesthetics;
import com.filmterrain.app.model.BuildingType;
import com.filmterrain.app.model.FilmingLocation;
import com.filmterrain.app.model.Project;
import com.filmterrain.app.model.User;
import com.filmterrain.app.repository.ProjectRepository;
import com.filmterrain.app.dto.FilmingLocationDto;
import com.filmterrain.app.dto.ProjectDto;
import com.filmterrain.app.dto.ProjectResponseDto;
import com.filmterrain.app.dto.UserResponseDto;

@Service
public class ProjectService {

    private final UserService userService;
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.userService = null;
        this.projectRepository = projectRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    /**
     * Converts Project entity to ProjectResponseDto
     * 
     * @param project The Project entity to convert
     * @return ProjectResponseDto with mapped data
     */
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

        return responseDto;
    }

    /**
     * Converts a list of Project entities to ProjectResponseDto list
     * 
     * @param projects List of Project entities
     * @return List of ProjectResponseDto
     */
    public List<ProjectResponseDto> toResponseDtoList(List<Project> projects) {
        if (projects == null || projects.isEmpty()) {
            return List.of();
        }

        return projects.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Get all projects as response DTOs
     * 
     * @return List of ProjectResponseDto
     */
    public List<ProjectResponseDto> getAllProjectsAsDto() {
        List<Project> projects = projectRepository.findAll();
        return toResponseDtoList(projects);
    }

    /**
     * Get all projects for a specific user
     * 
     * @param userId The ID of the user
     * @return List of Project entities for the user
     */
    public List<Project> getProjectsByUserId(Long userId) {
        return projectRepository.findByUserId(userId);
    }

    /**
     * Get all projects for a specific user as DTOs
     * 
     * @param userId The ID of the user
     * @return List of ProjectResponseDto for the user
     */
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

        return toResponseDto(projectRepository.save(project));
    }

    private Project getProject(ProjectDto projectDto) {
        Project project = new Project();
        User user = userService.getUserById(projectDto.getUserId());

        project.setProjectName(projectDto.getProjectName());
        project.setDescription(projectDto.getDescription());
        project.setUser(user);
        return project;
    }
}
