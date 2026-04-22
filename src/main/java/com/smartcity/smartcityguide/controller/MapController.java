package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.service.StudentService;

@Controller
public class MapController {

    @Autowired
    private TourismService tourismService;

    @Autowired
    private StudentService studentService;

    @Value("${google.maps.api.key}")
    private String googleMapsApiKey;

    @GetMapping("/map")
    public String showMap(Model model) {
        List<TouristPlace> places = tourismService.getAllPlaces();
        List<Institute> institutes = studentService.getAllInstitutes();
        
        model.addAttribute("places", places);
        model.addAttribute("institutes", institutes);
        model.addAttribute("apiKey", googleMapsApiKey);
        return "map";
    }
}
