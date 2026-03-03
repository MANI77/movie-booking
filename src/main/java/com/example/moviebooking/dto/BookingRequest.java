package com.example.moviebooking.dto;

import java.util.List;

/**
 * Request body used to create a booking.  Includes the show id and
 * the list of seat ids to reserve.
 */
public class BookingRequest {
    private Long showId;
    private List<Long> seatIds;

    public Long getShowId() { return showId; }
    public void setShowId(Long showId) { this.showId = showId; }
    public List<Long> getSeatIds() { return seatIds; }
    public void setSeatIds(List<Long> seatIds) { this.seatIds = seatIds; }
}
