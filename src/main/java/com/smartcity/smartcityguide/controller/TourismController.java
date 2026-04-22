package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/tourism")
public class TourismController {

    @Autowired
    private TourismService tourismService;

    @GetMapping
    public String listPlaces(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            Model model) {

        PageRequest pageable = PageRequest.of(page, size, Sort.by("name"));
        Page<TouristPlace> placesPage;

        if (search != null && !search.isBlank()) {
            placesPage = tourismService.searchPlacesPaged(search, pageable);
            model.addAttribute("search", search);
        } else if (category != null && !category.isBlank()) {
            placesPage = tourismService.getPlacesByCategoryPaged(category, pageable);
            model.addAttribute("selectedCategory", category);
        } else {
            placesPage = tourismService.getAllPlacesPaged(pageable);
        }

        model.addAttribute("places", placesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", placesPage.getTotalPages());
        model.addAttribute("totalItems", placesPage.getTotalElements());
        model.addAttribute("categories", tourismService.getAllCategories());

        return "tourism/list";
    }

    @GetMapping("/{slug}")
    public String placeDetail(@PathVariable String slug, Model model) {
        model.addAttribute("place", tourismService.getPlaceBySlug(slug));
        return "tourism/detail";
    }
}