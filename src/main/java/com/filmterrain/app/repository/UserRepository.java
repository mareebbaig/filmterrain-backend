package com.filmterrain.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmterrain.app.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
