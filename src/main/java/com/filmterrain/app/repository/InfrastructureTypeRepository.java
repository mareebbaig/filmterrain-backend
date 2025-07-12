package com.filmterrain.app.repository;

import com.filmterrain.app.model.InfrastructureType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InfrastructureTypeRepository extends JpaRepository<InfrastructureType, Long> {

    Optional<InfrastructureType> findByName(String name);

}
