package com.filmterrain.app.controller;

import com.filmterrain.app.dto.AestheticsDto;
import com.filmterrain.app.model.Aesthetics;
import com.filmterrain.app.service.AestheticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/aesthetics")
public class AestheticsController {

    private final AestheticsService aestheticsService;

    public AestheticsController(AestheticsService aestheticsService) {
        this.aestheticsService = aestheticsService;
    }

    @GetMapping
    public ResponseEntity<List<Aesthetics>> getAllAesthetics(){
        return ResponseEntity.ok(aestheticsService.getAllAesthetics());
    }

    @PostMapping
    public ResponseEntity<Aesthetics> postAesthetics(@RequestBody AestheticsDto aestheticsDto){
        Aesthetics aesthetics = aestheticsService.createNewAesthetics(aestheticsDto);
        return ResponseEntity.ok(aesthetics);
    }

}
