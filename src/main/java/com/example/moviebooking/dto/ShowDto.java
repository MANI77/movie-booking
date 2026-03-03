package com.example.moviebooking.dto;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Data Transfer Object returned by the show browsing API.
 * Contains simplified view of a Show for clients.
 */
public class ShowDto {
    private Long id;
    private String theatreName;
    private String movieTitle;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private double basePrice;

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTheatreName() { return theatreName; }
    public void setTheatreName(String theatreName) { this.theatreName = theatreName; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }
}
