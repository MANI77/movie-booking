package com.example.moviebooking.service;

import com.example.moviebooking.model.*;
import com.example.moviebooking.repository.*;
import com.example.moviebooking.exception.ResourceNotFoundException;
import com.example.moviebooking.exception.SeatUnavailableException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
/**
 * Service responsible for managing bookings.  Contains business rules
 * around seat availability and pricing discounts.
 */
public class BookingService {
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    public BookingService(ShowRepository showRepository, SeatRepository seatRepository,
                          BookingRepository bookingRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    /**
     * Attempt to book the given seats for a show.  The operation is
     * transactional: if any validation fails the entire transaction is rolled back.
     *
     * @param showId identifier of the show to book
     * @param seatIds list of seat identifiers
     * @return persisted Booking entity
     * @throws ResourceNotFoundException if the show or any seat cannot be found
     * @throws SeatUnavailableException if a seat is already booked or does not belong to the show
     */
    @Transactional
    public Booking bookSeats(Long showId, List<Long> seatIds) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found"));
        List<Seat> seats = seatRepository.findAllById(seatIds);
        if (seats.size() != seatIds.size()) {
            throw new ResourceNotFoundException("Some seats not found");
        }
        // check availability
        for (Seat s : seats) {
            if (!s.isAvailable() || !s.getShow().getId().equals(showId)) {
                throw new SeatUnavailableException("Seat " + s.getLabel() + " not available");
            }
        }
        // compute price with discounts
        double total = 0;
        int count = 0;
        for (Seat s : seats) {
            count++;
            double price = show.getBasePrice() + s.getPriceModifier();
            // third ticket 50% off
            if (count % 3 == 0) {
                price *= 0.5;
            }
            total += price;
        }
        // afternoon show discount 20%
        LocalTime start = show.getStartTime();
        if (start.isAfter(LocalTime.NOON) && start.isBefore(LocalTime.of(18, 0))) {
            total *= 0.8;
        }
        Booking booking = new Booking(show, total, LocalDateTime.now());
        Set<BookingSeat> bookingSeats = new HashSet<>();
        for (Seat s : seats) {
            s.setAvailable(false);
            seatRepository.save(s);
            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(s);
            bs.setPrice(show.getBasePrice() + s.getPriceModifier());
            bookingSeats.add(bs);
        }
        booking.setSeats(bookingSeats);
        booking.setTotalPrice(total);
        return bookingRepository.save(booking);
    }
}
