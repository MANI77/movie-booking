package com.example.moviebooking.service;

import com.example.moviebooking.model.Show;
import com.example.moviebooking.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * Service providing browsing of shows by movie, city and date.
 */

@Service
public class ShowService {
    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    /**
     * Browse theatres currently running the show (movie selected) in the town
     * including show timing by a chosen date.
     */
    public List<Show> findShows(Long movieId, String cityName, LocalDate date) {
        return showRepository.findByMovieIdAndTheatreCityNameIgnoreCaseAndDate(movieId, cityName, date);
    }
}
