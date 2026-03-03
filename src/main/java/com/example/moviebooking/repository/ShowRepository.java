package com.example.moviebooking.repository;

import com.example.moviebooking.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for Show entities including custom finder by movie, city and date.
 */
public interface ShowRepository extends JpaRepository<Show, Long> {
    List<Show> findByMovieIdAndTheatreCityNameIgnoreCaseAndDate(Long movieId, String cityName, LocalDate date);
}
