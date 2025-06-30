package com.filmterrain.app.service;

import com.filmterrain.app.dto.AestheticsDto;
import com.filmterrain.app.dto.BuildingTypeDto;
import com.filmterrain.app.exception.ResourceNotFoundException;
import com.filmterrain.app.model.Aesthetics;
import com.filmterrain.app.model.BuildingType;
import com.filmterrain.app.repository.AestheticsRepository;
import com.filmterrain.app.repository.BuildingTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BuildingTypeService {

    private final BuildingTypeRepository buildingTypeRepository;

    public BuildingTypeService(BuildingTypeRepository buildingTypeRepository) {
        this.buildingTypeRepository = buildingTypeRepository;
    }

    public List<BuildingType> getAllBuildingTypes(){
        return buildingTypeRepository.findAll();
    }

    public BuildingType getBuildingTypeByName(String name){
        return buildingTypeRepository.findByName(name).
                orElseThrow(() -> new ResourceNotFoundException("Building type not found with name " + name));
    }

    @Transactional
    public BuildingType createNewBuildingType(BuildingTypeDto buildingTypeDto){
        BuildingType buildingType = new BuildingType();
        buildingType.setName(buildingTypeDto.getName());

        return buildingTypeRepository.save(buildingType);
    }

}
