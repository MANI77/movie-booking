package com.example.moviebooking.config;

import com.example.moviebooking.model.*;
import com.example.moviebooking.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.IntStream;

@Configuration
/**
 * Populates sample data on startup; useful for development and testing.
 */
public class DataLoader {
    @Bean
    CommandLineRunner loadData(CityRepository cityRepo,
                               MovieRepository movieRepo,
                               TheatreRepository theatreRepo,
                               ShowRepository showRepo,
                               SeatRepository seatRepo) {
        return args -> {
            City city = new City("Metropolis");
            cityRepo.save(city);

            Movie movie = new Movie("The Great Adventure");
            movieRepo.save(movie);

            Theatre theatre = new Theatre("Grand Cinema", city);
            theatreRepo.save(theatre);

            Show show = new Show(theatre, movie, LocalDate.now(), LocalTime.of(14, 0), LocalTime.of(16, 0), 100);
            showRepo.save(show);

            // create seats
            IntStream.rangeClosed(1, 20).forEach(i -> {
                Seat seat = new Seat("A" + i, show, 0);
                seatRepo.save(seat);
            });
        };
    }
}
