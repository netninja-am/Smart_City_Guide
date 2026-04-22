package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String listInstitutes(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            Model model) {

        PageRequest pageable = PageRequest.of(page, size, Sort.by("name"));
        Page<Institute> institutesPage;

        if (search != null && !search.isBlank()) {
            institutesPage = studentService.searchInstitutesPaged(search, pageable);
            model.addAttribute("search", search);
        } else if (type != null && !type.isBlank()) {
            institutesPage = studentService.getInstitutesByTypePaged(type, pageable);
            model.addAttribute("selectedType", type);
        } else {
            institutesPage = studentService.getAllInstitutesPaged(pageable);
        }

        model.addAttribute("institutes", institutesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", institutesPage.getTotalPages());
        model.addAttribute("totalItems", institutesPage.getTotalElements());
        model.addAttribute("types", studentService.getAllTypes());

        return "student/list";
    }

    @GetMapping("/{slug}")
    public String instituteDetail(@PathVariable String slug, Model model) {
        model.addAttribute("institute", studentService.getInstituteBySlug(slug));
        return "student/detail";
    }
}