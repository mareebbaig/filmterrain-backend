package com.filmterrain.app.service;

import com.filmterrain.app.dto.InfrastructureTypeDto;
import com.filmterrain.app.exception.ResourceNotFoundException;
import com.filmterrain.app.model.InfrastructureType;
import com.filmterrain.app.repository.InfrastructureTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InfrastructureTypeService {

    private final InfrastructureTypeRepository infrastructureTypeRepository;

    public InfrastructureTypeService(InfrastructureTypeRepository infrastructureTypeRepository) {
        this.infrastructureTypeRepository = infrastructureTypeRepository;
    }

    @Transactional
    public InfrastructureType createInfrastructureType(InfrastructureTypeDto infrastructureTypeDto){
        InfrastructureType infrastructureType = new InfrastructureType();
        infrastructureType.setName(infrastructureTypeDto.getName());

        return infrastructureTypeRepository.save(infrastructureType);
    }

    public InfrastructureType findByName(String name){
        InfrastructureType infrastructureType = infrastructureTypeRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Infrastructure type not found with name " + name));

        return infrastructureType;
    }

}
