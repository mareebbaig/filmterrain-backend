package com.filmterrain.app.repository;

import com.filmterrain.app.model.FilmingHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmingHistoryRepository extends JpaRepository<FilmingHistory, Long> {

    Optional<List<FilmingHistory>> findByFilmingLocationId(Long id);

}
