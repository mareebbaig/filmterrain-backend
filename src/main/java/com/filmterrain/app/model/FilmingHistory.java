package com.filmterrain.app.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "filming_history")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FilmingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "filming_history_id")
    private Long id;

    @Column(name = "movie_name")
    private String movieName;

    @Column(name = "director")
    private String director;

    @Column(name = "filming_date")
    private LocalDateTime filmingDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filming_location_id")
    private FilmingLocation filmingLocation;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
