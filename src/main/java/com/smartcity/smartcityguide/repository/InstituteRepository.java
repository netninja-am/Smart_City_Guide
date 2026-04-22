package com.smartcity.smartcityguide.repository;

import com.smartcity.smartcityguide.model.Institute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface InstituteRepository extends JpaRepository<Institute, Long> {

    // Slug-based lookup
    Optional<Institute> findBySlug(String slug);

    // Non-paginated (for map, API)
    List<Institute> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description);

    List<Institute> findByType(String type);

    @Query("SELECT DISTINCT i.type FROM Institute i ORDER BY i.type")
    List<String> findDistinctTypes();

    // Paginated queries
    Page<Institute> findAll(Pageable pageable);

    Page<Institute> findByType(String type, Pageable pageable);

    Page<Institute> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description, Pageable pageable);
}