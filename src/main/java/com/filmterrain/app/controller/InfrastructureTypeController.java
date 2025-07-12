package com.filmterrain.app.controller;

import com.filmterrain.app.dto.InfrastructureTypeDto;
import com.filmterrain.app.model.InfrastructureType;
import com.filmterrain.app.service.InfrastructureTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/infrastructure-types")
public class InfrastructureTypeController {

    private final InfrastructureTypeService infrastructureTypeService;

    public InfrastructureTypeController(InfrastructureTypeService infrastructureTypeService) {
        this.infrastructureTypeService = infrastructureTypeService;
    }

    @PostMapping
    public ResponseEntity<InfrastructureType> postInfrastructureType(@RequestBody InfrastructureTypeDto infrastructureTypeDto){

        InfrastructureType infrastructureType = infrastructureTypeService.createInfrastructureType(infrastructureTypeDto);

        return ResponseEntity.ok(infrastructureType);
    }

}
