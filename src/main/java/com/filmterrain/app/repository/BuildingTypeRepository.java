package com.filmterrain.app.repository;

import com.filmterrain.app.model.BuildingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BuildingTypeRepository extends JpaRepository<BuildingType, Long> {

    Optional<BuildingType> findByName(String name);

}
