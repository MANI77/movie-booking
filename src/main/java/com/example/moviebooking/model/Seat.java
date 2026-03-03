package com.example.moviebooking.model;

import jakarta.persistence.*;

@Entity
/**
 * Represents a seat within a show; tracks availability and price modifier.
 */
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String label; // e.g., A1
    private boolean available = true;

    @ManyToOne
    private Show show;

    private double priceModifier; // additional charge or discount

    // constructors, getters, setters
    public Seat() {}
    public Seat(String label, Show show, double priceModifier) {
        this.label = label;
        this.show = show;
        this.priceModifier = priceModifier;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }
    public double getPriceModifier() { return priceModifier; }
    public void setPriceModifier(double priceModifier) { this.priceModifier = priceModifier; }
}
