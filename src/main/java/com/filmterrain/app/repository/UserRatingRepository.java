package com.filmterrain.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.filmterrain.app.model.UserRatings;


@Repository
public interface UserRatingRepository extends JpaRepository<UserRatings, Long> {
    @Query("SELECT AVG(ur.rating) FROM UserRatings ur WHERE ur.filmingLocation.id = :locationId")
    Double getAverageRatingForLocation(@Param("locationId") Long locationId);
}
