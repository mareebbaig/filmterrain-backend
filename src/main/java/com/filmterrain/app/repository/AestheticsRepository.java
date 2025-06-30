package com.filmterrain.app.repository;

import com.filmterrain.app.model.Aesthetics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AestheticsRepository extends JpaRepository<Aesthetics, Long> {

    Optional<Aesthetics> findByName(String name);

}
