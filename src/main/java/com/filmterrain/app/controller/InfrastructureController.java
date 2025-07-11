package com.filmterrain.app.controller;

import com.filmterrain.app.dto.InfrastructureDto;
import com.filmterrain.app.dto.InfrastructureResponseDto;
import com.filmterrain.app.service.InfrastructureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/infrastructures")
public class InfrastructureController {

    private final InfrastructureService infrastructureService;

    public InfrastructureController(InfrastructureService infrastructureService) {
        this.infrastructureService = infrastructureService;
    }

    @GetMapping
    public ResponseEntity<List<InfrastructureResponseDto>> getAllInfrastructure(){
        return ResponseEntity.ok(infrastructureService.getAllInfrastructure());
    }

    @PostMapping
    public ResponseEntity<InfrastructureResponseDto> postInfrastructure(@RequestBody InfrastructureDto infrastructureDto){
        InfrastructureResponseDto infrastructureResponseDto = infrastructureService.saveInfrastructure(infrastructureDto);
        return ResponseEntity.ok(infrastructureResponseDto);
    }

}
