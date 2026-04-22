package com.smartcity.smartcityguide.repository;

import com.smartcity.smartcityguide.model.TouristPlace;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TouristPlaceRepository extends JpaRepository<TouristPlace, Long> {

    // Slug-based lookup
    Optional<TouristPlace> findBySlug(String slug);

    // Non-paginated (for map, API)
    List<TouristPlace> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description);

    List<TouristPlace> findByCategory(String category);

    @Query("SELECT DISTINCT t.category FROM TouristPlace t ORDER BY t.category")
    List<String> findDistinctCategories();

    // Paginated queries
    Page<TouristPlace> findAll(Pageable pageable);

    Page<TouristPlace> findByCategory(String category, Pageable pageable);

    Page<TouristPlace> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description, Pageable pageable);
}