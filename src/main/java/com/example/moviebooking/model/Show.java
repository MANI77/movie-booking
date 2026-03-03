package com.example.moviebooking.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Entity
/**
 * A scheduled show of a movie at a specific theatre, date and time.
 */
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Theatre theatre;

    @ManyToOne
    private Movie movie;

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;

    // base price per seat
    private double basePrice;

    // constructors, getters, setters
    public Show() {}
    public Show(Theatre theatre, Movie movie, LocalDate date, LocalTime startTime, LocalTime endTime, double basePrice) {
        this.theatre = theatre;
        this.movie = movie;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.basePrice = basePrice;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Theatre getTheatre() { return theatre; }
    public void setTheatre(Theatre theatre) { this.theatre = theatre; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
}
