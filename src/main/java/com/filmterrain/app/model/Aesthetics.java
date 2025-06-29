package com.filmterrain.app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "aesthetics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Aesthetics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aesthetics_id")
    private Long id;

    @Column(name = "name")
    private String name;

    @OneToMany(mappedBy = "aesthetics")
    private List<FilmingLocation> filmingLocations;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
