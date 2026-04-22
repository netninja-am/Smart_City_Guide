package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/places")
public class TourismRestController {

    @Autowired
    private TourismService tourismService;

    @GetMapping
    public List<TouristPlace> getAllPlaces() {
        return tourismService.getAllPlaces();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TouristPlace> getPlaceById(@PathVariable Long id) {
        return ResponseEntity.ok(tourismService.getPlaceById(id));
    }

    @GetMapping("/category/{category}")
    public List<TouristPlace> getByCategory(@PathVariable String category) {
        return tourismService.getPlacesByCategory(category);
    }

    @GetMapping("/search")
    public List<TouristPlace> searchPlaces(@RequestParam String name) {
        return tourismService.searchPlaces(name);
    }

    @PostMapping
    public TouristPlace addPlace(@RequestBody TouristPlace place) {
        return tourismService.addPlace(place);
    }

    @PutMapping("/{id}")
    public TouristPlace updatePlace(@PathVariable Long id, @RequestBody TouristPlace place) {
        return tourismService.updatePlace(id, place);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlace(@PathVariable Long id) {
        tourismService.deletePlace(id);
        return ResponseEntity.noContent().build();
    }
}