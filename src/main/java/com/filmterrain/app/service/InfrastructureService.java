package com.filmterrain.app.service;

import com.filmterrain.app.dto.InfrastructureDto;
import com.filmterrain.app.dto.InfrastructureResponseDto;
import com.filmterrain.app.model.Infrastructure;
import com.filmterrain.app.model.InfrastructureType;
import com.filmterrain.app.repository.InfrastructureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InfrastructureService {

    private final InfrastructureRepository infrastructureRepository;
    private final InfrastructureTypeService infrastructureTypeService;


    public InfrastructureService(InfrastructureRepository infrastructureRepository, InfrastructureTypeService infrastructureTypeService) {
        this.infrastructureRepository = infrastructureRepository;
        this.infrastructureTypeService = infrastructureTypeService;
    }

    public List<InfrastructureResponseDto> getAllInfrastructure(){
        return infrastructureRepository.findAll()
                .stream().map(this::toDto)
                .toList();
    }

    @Transactional
    public InfrastructureResponseDto saveInfrastructure(InfrastructureDto infrastructureDto){
        Infrastructure infrastructure = toInfrastructureModel(infrastructureDto);
        InfrastructureType infrastructureType = infrastructureTypeService.findByName(infrastructureDto.getLocationType());
        infrastructure.setInfrastructureType(infrastructureType);

        Infrastructure savedInfrastructure = infrastructureRepository.save(infrastructure);

        return toDto(savedInfrastructure);
    }

    private Infrastructure toInfrastructureModel(InfrastructureDto dto){
        Infrastructure infrastructure = new Infrastructure();
        infrastructure.setLocationUrl(dto.getLocationUrl());
        infrastructure.setAddress(dto.getAddress());
        infrastructure.setLat(dto.getLat());
        infrastructure.setLng(dto.getLng());
        infrastructure.setLocationName(dto.getLocationName());
        return infrastructure;
    }

    private InfrastructureResponseDto toDto(Infrastructure infrastructure){
        InfrastructureResponseDto dto = new InfrastructureResponseDto();
        dto.setId(infrastructure.getId());
        dto.setLocationUrl(infrastructure.getLocationUrl());
        dto.setAddress(infrastructure.getAddress());
        dto.setLat(infrastructure.getLat());
        dto.setLng(infrastructure.getLng());
        dto.setLocationName(infrastructure.getLocationName());
        dto.setLocationType(infrastructure.getInfrastructureType().getName());
        return dto;
    }

}
