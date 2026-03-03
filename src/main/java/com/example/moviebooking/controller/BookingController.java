package com.example.moviebooking.controller;

import com.example.moviebooking.dto.BookingRequest;
import com.example.moviebooking.model.Booking;
import com.example.moviebooking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
/**
 * Controller exposing booking-related endpoints.
 */
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    /**
     * POST /api/bookings
     * Creates a new booking for the given show and seats.
     */
    @PostMapping
    public ResponseEntity<Booking> create(@RequestBody BookingRequest request) {
        Booking booking = bookingService.bookSeats(request.getShowId(), request.getSeatIds());
        return ResponseEntity.ok(booking);
    }
}
