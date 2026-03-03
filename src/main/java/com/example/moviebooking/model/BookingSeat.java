package com.example.moviebooking.model;

import jakarta.persistence.*;

@Entity
/**
 * Join entity linking a Booking with a Seat and storing price paid.
 */
public class BookingSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Booking booking;

    @ManyToOne
    private Seat seat;

    private double price;

    // constructors, getters, setters
    public BookingSeat() {}
    public BookingSeat(Booking booking, Seat seat, double price) {
        this.booking = booking;
        this.seat = seat;
        this.price = price;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }
    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}