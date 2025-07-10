package com.filmterrain.app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "filming_locations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmingLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "filming_location_id")
    private Long id;

    @Column(name = "location_name", nullable = false)
    private String locationName;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "lng")
    private Double lng;

    @Column(name = "location_url", nullable = false)
    private String locationUrl;

    @Column(name = "construction_year")
    private Integer constructionYear;

    @Column(name = "availability")
    private String availability;

    @Column(name = "permit_score")
    private Integer permitScore;

    @Column(name = "utility_connection")
    private String utilityConnection;

    @Column(name = "smoking")
    private Boolean smoking;

    @ManyToMany(mappedBy = "filmingLocations")
    private List<Project> projects = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "aesthetics_id")
    private Aesthetics aesthetics;

    @ManyToOne
    @JoinColumn(name = "building_type_id")
    private BuildingType buildingType;

    @ManyToMany
    @JoinTable(
            name = "location_tags",
            joinColumns = @JoinColumn(name = "filming_location_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> tags;

    @OneToMany(mappedBy = "filmingLocation")
    private List<LocationImage> locationImages;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
