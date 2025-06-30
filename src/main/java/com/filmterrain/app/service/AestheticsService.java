package com.filmterrain.app.service;

import com.filmterrain.app.dto.AestheticsDto;
import com.filmterrain.app.exception.ResourceNotFoundException;
import com.filmterrain.app.model.Aesthetics;
import com.filmterrain.app.repository.AestheticsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AestheticsService {

    private final AestheticsRepository aestheticsRepository;

    public AestheticsService(AestheticsRepository aestheticsRepository) {
        this.aestheticsRepository = aestheticsRepository;
    }

    public List<Aesthetics> getAllAesthetics(){
        return aestheticsRepository.findAll();
    }

    public Aesthetics getAestheticsByName(String name){
        return aestheticsRepository.findByName(name).
                orElseThrow(()-> new ResourceNotFoundException("Aesthetics not found with name " + name));
    }

    @Transactional
    public Aesthetics createNewAesthetics(AestheticsDto aestheticsDto){
        Aesthetics aesthetics = new Aesthetics();
        aesthetics.setName(aestheticsDto.getName());

        return aestheticsRepository.save(aesthetics);
    }

}
