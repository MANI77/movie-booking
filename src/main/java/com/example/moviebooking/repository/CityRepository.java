package com.example.moviebooking.repository;

import com.example.moviebooking.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository providing CRUD operations for City entities.
 */
public interface CityRepository extends JpaRepository<City, Long> {
    Optional<City> findByNameIgnoreCase(String name);
}
