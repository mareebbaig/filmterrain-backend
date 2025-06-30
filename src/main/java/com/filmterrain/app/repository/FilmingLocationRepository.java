package com.filmterrain.app.repository;

import com.filmterrain.app.model.FilmingLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmingLocationRepository extends JpaRepository<FilmingLocation, Long> {
}
