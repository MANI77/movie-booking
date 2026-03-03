package com.example.moviebooking.controller;

import com.example.moviebooking.dto.ShowDto;
import com.example.moviebooking.model.Show;
import com.example.moviebooking.service.ShowService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/shows")
/**
 * Controller exposing show-browsing endpoints.
 */
public class ShowController {
    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    /**
     * GET /api/shows/browse
     * Query parameters: movieId, city, date
     * Returns list of available shows matching the criteria.
     */
    @GetMapping("/browse")
    public List<ShowDto> browse(
            @RequestParam Long movieId,
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<Show> shows = showService.findShows(movieId, city, date);
        return shows.stream().map(this::toDto).collect(Collectors.toList());
    }

    private ShowDto toDto(Show show) {
        ShowDto dto = new ShowDto();
        dto.setId(show.getId());
        dto.setTheatreName(show.getTheatre().getName());
        dto.setMovieTitle(show.getMovie().getTitle());
        dto.setDate(show.getDate());
        dto.setStartTime(show.getStartTime());
        dto.setEndTime(show.getEndTime());
        dto.setBasePrice(show.getBasePrice());
        return dto;
    }
}
