package com.filmterrain.app.controller;

import com.filmterrain.app.dto.BuildingTypeDto;
import com.filmterrain.app.model.BuildingType;
import com.filmterrain.app.service.BuildingTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/building-types")
public class BuildingTypeController {

    private final BuildingTypeService buildingTypeService;

    public BuildingTypeController(BuildingTypeService buildingTypeService) {
        this.buildingTypeService = buildingTypeService;
    }

    @GetMapping
    public ResponseEntity<List<BuildingType>> getAllBuildingTypes(){
        return ResponseEntity.ok(buildingTypeService.getAllBuildingTypes());
    }

    @PostMapping
    public ResponseEntity<BuildingType> postBuildingType(@RequestBody BuildingTypeDto buildingTypeDto){
        BuildingType buildingType = buildingTypeService.createNewBuildingType(buildingTypeDto);
        return ResponseEntity.ok(buildingType);
    }

}
