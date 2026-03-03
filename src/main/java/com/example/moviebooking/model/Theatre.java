package com.example.moviebooking.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
/**
 * Theatre entity, associated with a city.
 */
public class Theatre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ManyToOne
    private City city;

    // constructors, getters, setters
    public Theatre() {}
    public Theatre(String name, City city) { this.name = name; this.city = city; }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
}
