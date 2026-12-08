package com.alpineguide.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Pitch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer pitchNumber;

    @Column(length = 2000)
    private String description;

    @Column(length = 1000)
    private String imageUrl;

    @NotNull(message = "grade este obligatoriu")
    @Min(value = 1, message = "grade trebuie sa fie intre 1 si 10")
    @Max(value = 10, message = "grade trebuie sa fie intre 1 si 10")
    private Integer grade;

    @NotNull(message = "lengthMeters este obligatoriu")
    @Positive(message = "lengthMeters trebuie sa fie pozitiv")
    private Double lengthMeters;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id")
    @JsonBackReference
    private Route route;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getPitchNumber() { return pitchNumber; }
    public void setPitchNumber(Integer pitchNumber) { this.pitchNumber = pitchNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Integer getGrade() { return grade; }
    public void setGrade(Integer grade) { this.grade = grade; }

    public Double getLengthMeters() { return lengthMeters; }
    public void setLengthMeters(Double lengthMeters) { this.lengthMeters = lengthMeters; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
}