package com.smartcity.smartcityguide.controller;

import com.smartcity.smartcityguide.model.Institute;
import com.smartcity.smartcityguide.model.TouristPlace;
import com.smartcity.smartcityguide.repository.InstituteRepository;
import com.smartcity.smartcityguide.repository.TouristPlaceRepository;
import com.smartcity.smartcityguide.repository.UserRepository;
import com.smartcity.smartcityguide.service.FileStorageService;
import com.smartcity.smartcityguide.service.StudentService;
import com.smartcity.smartcityguide.service.TourismService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private TourismService tourismService;
    @Autowired private StudentService studentService;
    @Autowired private UserRepository userRepository;
    @Autowired private TouristPlaceRepository touristPlaceRepository;
    @Autowired private InstituteRepository instituteRepository;
    @Autowired private FileStorageService fileStorageService;

    // ─── Dashboard ───────────────────────────────────────────
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalPlaces", touristPlaceRepository.count());
        model.addAttribute("totalInstitutes", instituteRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        return "admin/dashboard";
    }

    // ─── Tourist Places ───────────────────────────────────────
    @GetMapping("/places")
    public String listPlaces(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        Page<TouristPlace> placesPage = tourismService.getAllPlacesPaged(
                PageRequest.of(page, size, Sort.by("id").descending()));
        model.addAttribute("places", placesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", placesPage.getTotalPages());
        return "admin/places/list";
    }

    @GetMapping("/places/add")
    public String addPlaceForm(Model model) {
        model.addAttribute("place", new TouristPlace());
        model.addAttribute("action", "Add");
        return "admin/places/form";
    }

    @GetMapping("/places/edit/{id}")
    public String editPlaceForm(@PathVariable Long id, Model model) {
        model.addAttribute("place", tourismService.getPlaceById(id));
        model.addAttribute("action", "Edit");
        return "admin/places/form";
    }

    @PostMapping("/places/save")
    public String savePlace(@Valid @ModelAttribute TouristPlace place,
                            BindingResult result,
                            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("action", place.getId() == null ? "Add" : "Edit");
            model.addAttribute("errorMsg", "Please fix the validation errors below.");
            return "admin/places/form";
        }

        // Handle image upload
        if (imageFile != null && !imageFile.isEmpty()) {
            String uploadedPath = fileStorageService.store(imageFile);
            place.setImageUrl(uploadedPath);
        }

        tourismService.savePlaces(place);
        redirectAttributes.addFlashAttribute("successMsg",
                "Tourist place saved successfully.");
        return "redirect:/admin/places";
    }

    @PostMapping("/places/delete/{id}")
    public String deletePlace(@PathVariable Long id,
                              RedirectAttributes redirectAttributes) {
        tourismService.deletePlace(id);
        redirectAttributes.addFlashAttribute("successMsg",
                "Tourist place deleted successfully.");
        return "redirect:/admin/places";
    }

    // ─── Institutes ───────────────────────────────────────────
    @GetMapping("/institutes")
    public String listInstitutes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        Page<Institute> institutesPage = studentService.getAllInstitutesPaged(
                PageRequest.of(page, size, Sort.by("id").descending()));
        model.addAttribute("institutes", institutesPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", institutesPage.getTotalPages());
        return "admin/institutes/list";
    }

    @GetMapping("/institutes/add")
    public String addInstituteForm(Model model) {
        model.addAttribute("institute", new Institute());
        model.addAttribute("action", "Add");
        return "admin/institutes/form";
    }

    @GetMapping("/institutes/edit/{id}")
    public String editInstituteForm(@PathVariable Long id, Model model) {
        model.addAttribute("institute", studentService.getInstituteById(id));
        model.addAttribute("action", "Edit");
        return "admin/institutes/form";
    }

    @PostMapping("/institutes/save")
    public String saveInstitute(@Valid @ModelAttribute Institute institute,
                                BindingResult result,
                                @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("action", institute.getId() == null ? "Add" : "Edit");
            model.addAttribute("errorMsg", "Please fix the validation errors below.");
            return "admin/institutes/form";
        }

        // Handle image upload
        if (imageFile != null && !imageFile.isEmpty()) {
            String uploadedPath = fileStorageService.store(imageFile);
            institute.setImageUrl(uploadedPath);
        }

        studentService.saveInstitute(institute);
        redirectAttributes.addFlashAttribute("successMsg",
                "Institute saved successfully.");
        return "redirect:/admin/institutes";
    }

    @PostMapping("/institutes/delete/{id}")
    public String deleteInstitute(@PathVariable Long id,
                                  RedirectAttributes redirectAttributes) {
        studentService.deleteInstitute(id);
        redirectAttributes.addFlashAttribute("successMsg",
                "Institute deleted successfully.");
        return "redirect:/admin/institutes";
    }

    // ─── Users ───────────────────────────────────────────────
    @GetMapping("/users")
    public String listUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        Page<com.smartcity.smartcityguide.model.User> usersPage =
                userRepository.findAll(PageRequest.of(page, size, Sort.by("id").descending()));
        model.addAttribute("users", usersPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", usersPage.getTotalPages());
        return "admin/users/list";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                             RedirectAttributes redirectAttributes) {
        com.smartcity.smartcityguide.model.User user = userRepository.findById(id).orElse(null);
        if (user != null && "ROLE_ADMIN".equals(user.getRole().getName())) {
            redirectAttributes.addFlashAttribute("errorMsg", "Security Violation: Cannot delete a core Admin account!");
            return "redirect:/admin/users";
        }

        userRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMsg", "User deleted successfully.");
        return "redirect:/admin/users";
    }
}