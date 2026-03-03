package com.example.moviebooking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
/**
 * Customer booking record linking a show to a set of seats with total price.
 */
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime bookingTime;
    private double totalPrice;

    @ManyToOne
    private Show show;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "booking")
    private Set<BookingSeat> seats;

    // constructors, getters, setters
    public Booking() {}
    public Booking(Show show, double totalPrice, LocalDateTime bookingTime) {
        this.show = show;
        this.totalPrice = totalPrice;
        this.bookingTime = bookingTime;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }
    public Set<BookingSeat> getSeats() { return seats; }
    public void setSeats(Set<BookingSeat> seats) { this.seats = seats; }
}