package com.smartcity.smartcityguide.service;

import com.smartcity.smartcityguide.exception.ResourceNotFoundException;
import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.repository.TouristPlaceRepository;
import com.smartcity.smartcityguide.util.SlugUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourismService {

    @Autowired
    private TouristPlaceRepository touristPlaceRepository;

    // ─── Non-paginated (for map, API, etc.) ──────────────────
    public List<TouristPlace> getAllPlaces() {
        return touristPlaceRepository.findAll();
    }

    public TouristPlace getPlaceById(Long id) {
        return touristPlaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Place not found with id: " + id));
    }

    public TouristPlace getPlaceBySlug(String slug) {
        return touristPlaceRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Place not found: " + slug));
    }

    public List<TouristPlace> getPlacesByCategory(String category) {
        return touristPlaceRepository.findByCategory(category.toUpperCase());
    }

    public List<TouristPlace> searchPlaces(String keyword) {
        return touristPlaceRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }

    public List<String> getAllCategories() {
        return touristPlaceRepository.findDistinctCategories();
    }

    // ─── Paginated queries ───────────────────────────────────
    public Page<TouristPlace> getAllPlacesPaged(Pageable pageable) {
        return touristPlaceRepository.findAll(pageable);
    }

    public Page<TouristPlace> getPlacesByCategoryPaged(String category, Pageable pageable) {
        return touristPlaceRepository.findByCategory(category, pageable);
    }

    public Page<TouristPlace> searchPlacesPaged(String keyword, Pageable pageable) {
        return touristPlaceRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword, pageable);
    }

    // ─── CRUD ────────────────────────────────────────────────
    public TouristPlace addPlace(TouristPlace place) {
        generateSlugIfNeeded(place);
        return touristPlaceRepository.save(place);
    }

    public TouristPlace updatePlace(Long id, TouristPlace updatedPlace) {
        TouristPlace existing = getPlaceById(id);
        existing.setName(updatedPlace.getName());
        existing.setCategory(updatedPlace.getCategory());
        existing.setAddress(updatedPlace.getAddress());
        existing.setLatitude(updatedPlace.getLatitude());
        existing.setLongitude(updatedPlace.getLongitude());
        existing.setRating(updatedPlace.getRating());
        existing.setDescription(updatedPlace.getDescription());
        existing.setImageUrl(updatedPlace.getImageUrl());
        // Regenerate slug if name changed
        existing.setSlug(SlugUtils.generateSlug(updatedPlace.getName()));
        return touristPlaceRepository.save(existing);
    }

    public void deletePlace(Long id) {
        TouristPlace existing = getPlaceById(id);
        touristPlaceRepository.delete(existing);
    }

    public TouristPlace savePlaces(TouristPlace place) {
        generateSlugIfNeeded(place);
        return touristPlaceRepository.save(place);
    }

    private void generateSlugIfNeeded(TouristPlace place) {
        if (place.getSlug() == null || place.getSlug().isBlank()) {
            String baseSlug = SlugUtils.generateSlug(place.getName());
            String slug = baseSlug;
            int counter = 1;
            while (touristPlaceRepository.findBySlug(slug).isPresent()) {
                slug = baseSlug + "-" + counter++;
            }
            place.setSlug(slug);
        }
    }
}