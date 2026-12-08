package com.alpineguide.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name este obligatoriu")
    private String name;

    private String openedBy;

    private Integer yearOpened;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "crag_id")
    @JsonBackReference
    private Crag crag;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Pitch> pitches = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOpenedBy() { return openedBy; }
    public void setOpenedBy(String openedBy) { this.openedBy = openedBy; }

    public Integer getYearOpened() { return yearOpened; }
    public void setYearOpened(Integer yearOpened) { this.yearOpened = yearOpened; }

    public Crag getCrag() { return crag; }
    public void setCrag(Crag crag) { this.crag = crag; }

    public List<Pitch> getPitches() { return pitches; }
    public void setPitches(List<Pitch> pitches) { this.pitches = pitches; }
}