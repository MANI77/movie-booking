package com.example.moviebooking.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
/**
 * Represents a city where theatres are located.
 */
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    // constructors, getters, setters
    public City() {}
    public City(String name) { this.name = name; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
